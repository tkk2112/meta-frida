project(
  'frida-gum-sdk-smoketest',
  'c',
  version: '1.0',
  default_options: ['c_std=c11'],
)

gum_dep = dependency(
  'frida-gum-1.0',
  method: 'pkg-config',
  static: true,
  required: true,
)

executable(
  'frida-gum-sdk-smoketest',
  'main.c',
  dependencies: [gum_dep],
  link_args: [
    '-Wl,-rpath,@executable_path/../lib/frida/lib',
    '-Wl,-rpath,@executable_path/../lib',
  ],
  install: true,
)
