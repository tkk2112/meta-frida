# SPDX-License-Identifier: MIT

import shlex
from pathlib import Path

from oeqa.core.decorator.depends import OETestDepends
from oeqa.runtime.case import OERuntimeTestCase


class FridaDarwinSdkTest(OERuntimeTestCase):
    @OETestDepends(["ssh.SSHTest.test_ssh"])
    def test_linux_sample(self):
        archive = Path(self.tc.td["FRIDA_DARWIN_SMOKE_ARCHIVE"])
        self.assertTrue(archive.is_file(), f"Missing Darwin SDK sample: {archive}")

        status, output = self.target.run("mktemp -d /tmp/frida-sdk-smoke.XXXXXX")
        self.assertEqual(status, 0, output)
        workdir = output.strip()
        directory = shlex.quote(workdir)
        self.addCleanup(self.target.run, f"rm -rf -- {directory}")

        self.target.copyTo(str(archive), f"{workdir}/sample.tar.gz")
        status, output = self.target.run(
            f"tar -xzf {directory}/sample.tar.gz -C {directory}", timeout=30
        )
        self.assertEqual(status, 0, output)

        for language, program, expected in (
            ("C", "smoke-c", "Yocto SDK C smoke test"),
            ("C++", "smoke-cxx", "result=18"),
        ):
            with self.subTest(language=language):
                status, output = self.target.run(
                    f"cd {directory}/linux-smoke && "
                    "sysroot/lib/ld-linux-aarch64.so.1 --library-path sysroot/lib "
                    f"./{program}",
                    timeout=30,
                )
                self.assertEqual(status, 0, output)
                self.assertEqual(output.strip(), expected)
                self.logger.info(
                    "PASS: Darwin SDK %s sample ran in the Linux ARM64 guest",
                    language,
                )
