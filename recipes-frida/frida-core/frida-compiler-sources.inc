# SPDX-License-Identifier: MIT

# Frida Core 17.30.0 compiler go.sum and package-lock.json.
FRIDA_COMPILER_SRC_URI = "\
    gomod://github.com/Microsoft/go-winio;version=v0.6.2;sha256sum=cd007bdb877a578efde2780bf5dd2f57dd557b5b08c3614597b820d0369ebb0f \
    gomod://github.com/evanw/esbuild;version=v0.25.5;sha256sum=c8de1a09baac671423b900f672612033c8b67078b549c5ffbe8e4645ab0d6454 \
    gomod://github.com/frida/TypeScript/tsc;version=v0.0.0-20260906185614-e00a6a37c16e;sha256sum=4da08cc0e476dcfbef14bf88e50f731644a48924a53e9bb61ba123be0df48a35 \
    gomod://github.com/go-json-experiment/json;version=v0.0.0-20260623181947-01eb4420fa68;sha256sum=54e45770eb951a295e9c4613e8ab8dba929fe0e2b404a07d1f63447a895f750a \
    gomod://github.com/google/go-cmp;version=v0.7.0;sha256sum=64a9ce046f2c320e3783fba0d1f4a15f8a18f0b009b67bf27f7630919db3f539 \
    gomod://github.com/klauspost/compress;version=v1.19.0;sha256sum=2eaca328cea81dd4797b6eeadc0fe56cfe501e43fca5d1512f12b39d47e0d8f6 \
    gomod://github.com/klauspost/cpuid/v2;version=v2.2.10;sha256sum=db89665fa22cef477dc551b72d49707c516b749c17ed154bf67eb8081ee08dff \
    gomod://github.com/mackerelio/go-osstat;version=v0.2.7;sha256sum=0caac3de4d3a63829ed97214fccbc0e0eb7e770c037dc4c8c4dec9e91672f01c \
    gomod://github.com/peter-evans/patience;version=v0.3.0;sha256sum=c906874fce4ff10415a537779adbad62414240af8e3be1db0170fa50360a5f90 \
    gomod://github.com/zeebo/assert;version=v1.3.0;sha256sum=1f01421d74ff37cb8247988155be9e6877d336029bcd887a1d035fd32d7ab6ae \
    gomod://github.com/zeebo/xxh3;version=v1.1.0;sha256sum=0cd36657902317f81f3d31b217ebaca6f98dfb665f1af611d1db0904a689bcd1 \
    gomod://golang.org/x/sync;version=v0.21.0;sha256sum=ee65459023de7f24836f6e2123144b5329bd0a4d05a87c3c448509378e2e6be7 \
    gomod://golang.org/x/sys;version=v0.0.0-20220715151400-c0bba94af5f8;mod=1;sha256sum=f033333096fe198f3151deed93f2deba74e50bbfe7739134045bc3b7ce4a5024 \
    gomod://golang.org/x/sys;version=v0.46.0;sha256sum=36dc83b6bc5884d260cdbd9d09e597b1eed64d15dfdc374ca6e31aef99d533d7 \
    gomod://golang.org/x/text;version=v0.38.0;sha256sum=be98266212ac63cdc78631ae0ff8f783e0f5e47d9b6094c11ffebe43fd0424b3 \
    gomod://gotest.tools/v3;version=v3.5.2;sha256sum=d7c40ae135e4a34dee9ca4847ad18208f138847721e693647b897259287a1d4b \
    https://registry.npmjs.org/@frida/assert/-/assert-3.0.2.tgz;sha256sum=27b33a3814c2ba74e448752f5852db009e738a68309d769d638c942e5bfb7eac;downloadfilename=frida-compiler-17.30.0-01.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/base64-js/-/base64-js-2.0.3.tgz;sha256sum=a6df62a8b3f75a4269095678c6343cd8ab01bdb4c340fa44cf1d403451e5f724;downloadfilename=frida-compiler-17.30.0-02.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/buffer/-/buffer-7.1.0.tgz;sha256sum=011a22c19ea3f004923883beeb10f0c0b6f10b45c2e78e5d651e5f668e459a1c;downloadfilename=frida-compiler-17.30.0-03.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/crypto/-/crypto-1.1.0.tgz;sha256sum=7e838e02237dc88e0a4dc90a995044c7129c7d8903e83c317002065b0cbd7437;downloadfilename=frida-compiler-17.30.0-04.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/depd/-/depd-1.0.0.tgz;sha256sum=22797e36620443957403302f1736c20dea19d821d46dae2d743d10ce6fe97ac2;downloadfilename=frida-compiler-17.30.0-05.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/diagnostics_channel/-/diagnostics_channel-1.0.0.tgz;sha256sum=39b7a7f242c41e6fd3d418908ad286f44b974fa34ca0f63c9ba36a509410ae0b;downloadfilename=frida-compiler-17.30.0-06.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/events/-/events-4.0.4.tgz;sha256sum=d8e538420905e50de48fdb5313a0ff858b68619e591cdc78c4d402be206d24ea;downloadfilename=frida-compiler-17.30.0-07.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/fetch/-/fetch-1.0.0.tgz;sha256sum=ab57e9c9e030d9f958748e5e7afa292b77d98d133764fa70cae00a665d8db97f;downloadfilename=frida-compiler-17.30.0-08.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/http-parser-js/-/http-parser-js-1.1.0.tgz;sha256sum=462fbc2a5f01f2bd0abf77f271445c7b4606a013ac9bd118e1099a209679bf73;downloadfilename=frida-compiler-17.30.0-09.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/http/-/http-4.0.2.tgz;sha256sum=3cedc6ee7c6183342a1da73e1db6eb4fd0b0cfbe186721c766286b8d350e86bf;downloadfilename=frida-compiler-17.30.0-10.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/https/-/https-1.0.0.tgz;sha256sum=f0d3e1914b511bcb374b0eeb60f4e53d68cd1c20144953b358aabd4c244d3cae;downloadfilename=frida-compiler-17.30.0-11.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/ieee754/-/ieee754-2.0.2.tgz;sha256sum=690c2fb186206abd4917e7c8c6139091b8cc469cc717e3495f47fa7f55e109c4;downloadfilename=frida-compiler-17.30.0-12.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/net/-/net-5.0.0.tgz;sha256sum=912cfe7e140c3325674554f2e51918296a3613c4fcb47aaf93ed677e96d066a8;downloadfilename=frida-compiler-17.30.0-13.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/os/-/os-1.0.2.tgz;sha256sum=483f4f73648db54dca39620335939826bd9ba247b3223b53b4c591fe35d9c767;downloadfilename=frida-compiler-17.30.0-14.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/path/-/path-2.0.3.tgz;sha256sum=79c480b42fdf8b3297f0dfc032f0c3f58a6c2c7678dec37ae456326dec264add;downloadfilename=frida-compiler-17.30.0-15.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/process/-/process-1.3.0.tgz;sha256sum=e6cbb4895e4e6f2991dc6fa8f6dcdc61e704eb1686e0b5b54f6d561b62f5a94a;downloadfilename=frida-compiler-17.30.0-16.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/punycode/-/punycode-3.0.0.tgz;sha256sum=a0aa827f61ea5898eb7253efc904378b38b6cce9622961730cbaeec7aef9717b;downloadfilename=frida-compiler-17.30.0-17.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/querystring/-/querystring-1.0.0.tgz;sha256sum=1055ff70cabda6e81f6685e2d93519dcbae6cf2ecd41dd43e3afdd82990dd3cd;downloadfilename=frida-compiler-17.30.0-18.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/readable-stream/-/readable-stream-4.1.3.tgz;sha256sum=21cf57482a7193ca063ea598534509ee647999b61a53d9e8d85a858d2f70ff23;downloadfilename=frida-compiler-17.30.0-19.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/reserved-words/-/reserved-words-1.0.0.tgz;sha256sum=a46c84bb7b2ee4a197cd7b72a9b86efea84e774513aef7bd7a853ee5efd0a68a;downloadfilename=frida-compiler-17.30.0-20.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/stream/-/stream-1.0.2.tgz;sha256sum=a0caffdedea8afc8047a7f557d251b8b0eeeb29e8dcb9b8d4938482feca0cc1d;downloadfilename=frida-compiler-17.30.0-21.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/string_decoder/-/string_decoder-2.0.0.tgz;sha256sum=e75d268aa86814cc7d08b51ec0e16bf87949f417c2ddc04ccb42fdbab03e80a5;downloadfilename=frida-compiler-17.30.0-22.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/timers/-/timers-3.0.0.tgz;sha256sum=1d9bab660050c320093869181560f5452db461e191c4d97384ad4f441dfe154f;downloadfilename=frida-compiler-17.30.0-23.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/tty/-/tty-1.0.0.tgz;sha256sum=cdc20a5a81e0fbe8d1a011c056903a8f7d509e47afcde3f25119d3e12134a7c5;downloadfilename=frida-compiler-17.30.0-24.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/url/-/url-1.0.2.tgz;sha256sum=728af447877d85534815c70e45ddc053566a864c691f2ec5f00e37589d2726ea;downloadfilename=frida-compiler-17.30.0-25.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/util/-/util-1.0.3.tgz;sha256sum=4022fba8164bfdd2e320ea6f8853a772d7e12328d81972e5d29aab19a6ae2a52;downloadfilename=frida-compiler-17.30.0-26.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/vm/-/vm-2.0.0.tgz;sha256sum=a4dead29fb4c758baf25ef0697e9626f78bdbaf3254d432005e5480b34c94306;downloadfilename=frida-compiler-17.30.0-27.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@frida/web-streams/-/web-streams-1.0.0.tgz;sha256sum=cb6d905e1c76d25144672dfe4f16214fc0a90e1215ccf3c8003a36f681def86e;downloadfilename=frida-compiler-17.30.0-28.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@types/frida-gum/-/frida-gum-19.13.0.tgz;sha256sum=cfa965b5117b1d42d2210e909fa9de65e7e5f90c773493cc64127e5385f90877;downloadfilename=frida-compiler-17.30.0-29.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/@types/node/-/node-18.19.103.tgz;sha256sum=f527da17929b09ceb05e4828b31fc1fbc200ad4716414aa01d2ca2d7d9d89723;downloadfilename=frida-compiler-17.30.0-30.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/base64-js/-/base64-js-1.5.1.tgz;sha256sum=b1b7a945b52685269083425216d6597e33d97bf21699d656e92fdb3eb5210a85;downloadfilename=frida-compiler-17.30.0-31.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/frida-fs/-/frida-fs-8.1.2.tgz;sha256sum=de0d7302c1cfacff164ad87818df9258589aed475ad878f4655ec940a5b49722;downloadfilename=frida-compiler-17.30.0-32.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/http-parser-js/-/http-parser-js-0.5.10.tgz;sha256sum=ab1672c31c6392825adaf4b61796a979beeea0daaffb10484f0da20238fd94e4;downloadfilename=frida-compiler-17.30.0-33.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/ieee754/-/ieee754-1.2.1.tgz;sha256sum=8ef14b9b397e339db89db97881fb714f49319d8f0eb1275901f45567b28f9dac;downloadfilename=frida-compiler-17.30.0-34.tgz;subdir=frida-compiler-npm;unpack=0 \
    https://registry.npmjs.org/undici-types/-/undici-types-5.26.5.tgz;sha256sum=503bffdea1bee0526fb2ac75a4ac01ee5e712f251fabdeb8da4b408a519ed465;downloadfilename=frida-compiler-17.30.0-35.tgz;subdir=frida-compiler-npm;unpack=0 \
"
