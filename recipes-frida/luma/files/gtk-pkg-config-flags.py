import json
import re
import shlex
import subprocess
import sys
from pathlib import Path

path = Path(sys.argv[1])
manifest = path.read_text()
flags = {}
pattern = r"pkgConfigFlags\(\[([^]]+)\](, libs: true)?\)"
for packages, libs in re.findall(pattern, manifest):
    mode = "--libs" if libs else "--cflags"
    modules = re.findall(r'"([^"]+)"', packages)
    flags[" ".join([mode, *modules])] = shlex.split(
        subprocess.check_output(["pkg-config", mode, *modules], text=True)
    )
needle = '    guard let pkgConfigPath = findOnPath("pkg-config") else { return [] }'
replacement = """    if let value = ProcessInfo.processInfo.environment["LUMA_GTK_PKG_CONFIG_FLAGS"],
       let flags = try? JSONDecoder().decode([String: [String]].self, from: Data(value.utf8)) {
        let key = ([libs ? "--libs" : "--cflags"] + packages).joined(separator: " ")
        return flags[key] ?? []
    }"""
if replacement not in manifest:
    assert manifest.count(needle) == 1
    path.write_text(manifest.replace(needle, replacement + "\n" + needle))
print(json.dumps(flags))
