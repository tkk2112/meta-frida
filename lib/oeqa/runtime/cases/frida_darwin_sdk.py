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

        status, output = self.target.run(
            f"cd {directory}/linux-smoke && "
            "sysroot/lib/ld-linux-aarch64.so.1 --library-path sysroot/lib ./smoke-c",
            timeout=30,
        )
        self.assertEqual(status, 0, output)
        self.assertEqual(output.strip(), "Yocto SDK C smoke test")
        self.logger.info("PASS: Darwin SDK sample ran in the Linux ARM64 guest")
