# meta-frida

OpenEmbedded/Yocto Wrynose layer for Frida. Add it alongside OE-Core to build
Frida packages for embedded Linux. The development configurations use Poky and
`qemuarm64` as the reference target.

| Configuration | SDK host | Output |
| --- | --- | --- |
| `dev/kas/base.yml` | | Linux arm64 target image |
| `dev/kas/sdk.yml` | Linux | Linux arm64 cross SDK with SDK-host Frida bindings and tools |
| `dev/kas/darwin-sdk.yml` | macOS arm64 | Linux arm64 cross SDK with GCC, CMake, Meson, Ninja, pkg-config and Python |
| `dev/kas/darwin-frida-gum.yml` | macOS arm64 | The cross SDK plus the native Frida Gum C API |

The Darwin configurations use the macOS 14.5 build SDK with a pinned
`meta-darwin` layer. See the [companion layer](https://github.com/tkk2112/meta-darwin/tree/wrynose)
for the Apple SDK requirements. Darwin cross-GDB is currently excluded from the
SDK configurations. The Gum configuration is scoped to the C API. These Darwin
profiles select the Frida shell installer, which uses macOS system tools for
relocation and signing.

## Linux validation

The build wrapper requires Docker or Podman. It runs kas in a Linux container
and keeps downloads, shared state, and build outputs in a named volume. Use
`uv` and Python 3.14 for the host-side checks.

```sh
make check-format lint test-unit
make test-target
make test-sdk
```

`make test-target` builds the image and runs the Frida tests in QEMU.
`make test-sdk` builds the Linux SDK and checks the installed CLI, Python
bindings, and private libraries. To validate an existing installer on a matching
Linux host, use `sh tests/sdk/smoke.sh /path/to/linux-sdk.sh`.

## Build an Apple Silicon SDK

```sh
./dev/scripts/build-darwin-sdk
./dev/scripts/build-darwin-sdk --gum
```

The wrapper exports the shell installer and its manifests to `dev/out/sdk/`.
Set `YOCTO_OUTPUT_DIR` to export them elsewhere. The Gum installer name ends
in `-frida-gum.sh`.

To test changes in a local checkout of the companion layer, set
`META_DARWIN_LOCAL=/absolute/path/to/meta-darwin` when running the build script.
The wrapper mounts that layer read-only. When invoking `dev/scripts/yocto`
directly, append `:dev/kas/darwin-local.yml` to the selected Darwin configuration
to use the mount.

## Test an Apple Silicon SDK

On an Apple Silicon Mac, pass the generated installer to the smoke script.
Use `--gum` for the Gum installer. The native Gum consumer build requires Apple
Command Line Tools or Xcode.

```sh
./dev/scripts/test-darwin-sdk --linux-output dev/out/sdk /path/to/darwin-sdk.sh
./dev/scripts/test-darwin-sdk --gum /path/to/darwin-sdk-frida-gum.sh
```

The script installs at a temporary path, verifies relocation and SDK tools, and
builds Linux arm64 programs with GCC, CMake and Meson. The Gum check runs the
packaged test and builds and runs a second native consumer using installed headers,
libraries, and pkg-config metadata.

Copy `linux-smoke.tar.gz` to a Linux machine with QEMU user emulation to run the
cross-compiled C sample using the SDK's target loader and libc.

```sh
tar -xzf linux-smoke.tar.gz
qemu-aarch64 -L linux-smoke/sysroot ./linux-smoke/smoke-c
```

The sample prints `Yocto SDK C smoke test`. For a Darwin SDK release, record this
result and the Apple Silicon smoke result alongside the installer manifests.
