#!/usr/bin/env python3
import os
import re
import shlex
import sys
from pathlib import Path


def source_arguments(arguments):
    yield from arguments
    for index, argument in enumerate(arguments):
        if argument.startswith("@"):
            response = Path(argument[1:])
        elif argument == "-filelist" and index + 1 < len(arguments):
            response = Path(arguments[index + 1])
        else:
            continue
        if response.is_file():
            yield from shlex.split(response.read_text())


build = Path(os.environ["LUMA_SWIFT_BUILD"]).resolve()
for argument in source_arguments(sys.argv[1:]):
    path = Path(argument)
    if (
        path.name != "resource_bundle_accessor.swift"
        or not path.resolve().is_relative_to(build)
    ):
        continue
    text = path.read_text()
    updated = re.sub(
        r'^        let buildPath = ".*"\n', "", text, count=1, flags=re.MULTILINE
    )
    updated = updated.replace(
        "preferredBundle ?? Bundle(path: buildPath)", "preferredBundle"
    )
    updated = updated.replace(r" or \(buildPath)", "")
    if updated != text:
        path.write_text(updated)

compiler = os.environ["LUMA_SWIFTC"]
os.execv(compiler, [compiler, *sys.argv[1:]])
