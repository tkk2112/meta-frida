import sys
from pathlib import Path

compiler = Path(sys.argv[1]) / "Sources/LumaBundleCompiler/main.swift"
text = compiler.read_text()
replacement = """                guard fm.fileExists(atPath: stagingDir + "/node_modules") else {
                    throw ToolError.buildFailed("Missing BitBake-staged npm dependencies.")
                }
"""
if replacement not in text:
    start = text.index("                func installWithNPM() throws {")
    end = text.index("\n                let stagingLockfile", start)
    compiler.write_text(text[:start] + replacement + text[end:])
