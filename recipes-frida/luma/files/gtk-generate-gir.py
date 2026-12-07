import re
import subprocess
import sys
from pathlib import Path

packages = Path(sys.argv[1])
if sys.argv[2:] == ["--prepare"]:
    utilities = packages / "gir2swift/Sources/libgir2swift/utilities"
    system = utilities / "System.swift"
    text = system.read_text()
    helper = """import Foundation
import Glibc

func waitForProcessStatus(_ process: Process) -> Int {
    var status: Int32 = 0
    var pid: Int32
    repeat {
        pid = waitpid(process.processIdentifier, &status, 0)
    } while pid < 0 && errno == EINTR
    if pid < 0 {
        guard errno == ECHILD else { return 1 }
        process.waitUntilExit()
        return Int(process.terminationStatus)
    }
    let signal = status & 0x7f
    return signal == 0 ? Int((status >> 8) & 0xff) : 128 + Int(signal)
}
"""
    if helper not in text:
        previous_wait = (
            "process.waitUntilExit()\n        return Int(process.terminationStatus)"
        )
        assert text.count(previous_wait) == 1
        text = text.replace(previous_wait, "return waitForProcessStatus(process)")
        system.write_text(text.replace("import Foundation", helper, 1))

    postprocessing = utilities / "postprocessing.swift"
    text = postprocessing.read_text()
    wait = 'precondition(waitForProcessStatus($0) == 0, "GIR postprocessor failed")'
    if wait not in text:
        assert text.count("$0.waitUntilExit()") == 2
        postprocessing.write_text(text.replace("$0.waitUntilExit()", wait))
    sys.exit(0)

launcher = sys.argv[2:]
plugin = re.compile(
    r',\n\s*plugins:\s*\[\s*\.plugin\(name: "gir2swift-plugin", '
    r'package: "gir2swift"\)\s*\]'
)
for package in sorted(packages.glob("swift*")):
    manifest = package / "Package.swift"
    text = manifest.read_text()
    match = plugin.search(text)
    if match is None:
        continue
    target_declaration = text[text.rindex(".target(", 0, match.start()) : match.start()]
    name = re.search(r'\bname:\s*"([^"]+)"', target_declaration)[1]
    target = package / "Sources" / name
    if not target.is_dir():
        raise ValueError(f"Missing Swift target: {target}")
    print(f"Generating GIR bindings for {name}", flush=True)
    subprocess.run(
        [*launcher, "--alpha-names", "-w", package, "-t", target, "-o", target],
        check=True,
        timeout=120,
    )
    manifest.write_text(text[: match.start()] + text[match.end() :])
