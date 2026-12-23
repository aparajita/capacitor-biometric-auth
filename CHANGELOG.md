# Changelog

All notable changes to this project will be documented in this file. See [commit-and-tag-version](https://github.com/absolute-version/commit-and-tag-version) for commit guidelines.

## [11.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v10.0.0...v11.0.0) (2026-12-23)

### ⚠ BREAKING CHANGES

* upgrade to Capacitor 9

### Features

* drop CocoaPods support and consolidate the demo apps ([9ec9da6](https://github.com/aparajita/capacitor-biometric-auth/commit/9ec9da6816921ece0f780d4d49d1ca592701a3f6))
* upgrade to Capacitor 9 ([f1fbfe5](https://github.com/aparajita/capacitor-biometric-auth/commit/f1fbfe598220dd7e49ad92546ab7ac8491f9a17a))

### Bug Fixes

* commit the demo's capacitor-ios symlink ([9a62acf](https://github.com/aparajita/capacitor-biometric-auth/commit/9a62acfa82c5ecea582ff870d6f0bf25f2f71449))
* correct the Android prompt title and error message ([2479d71](https://github.com/aparajita/capacitor-biometric-auth/commit/2479d7170b0f0f1dcdffdbafc8d0bade18ec486b))
* correct the demo's biometry selection and error display ([966e12a](https://github.com/aparajita/capacitor-biometric-auth/commit/966e12a5d79717142564de2b33878290f16d429b))
* correct the web simulation ([6e423d2](https://github.com/aparajita/capacitor-biometric-auth/commit/6e423d2414d885bef830cf03fb945237e355de85))
* detect biometry on Android 9 and older ([f6118eb](https://github.com/aparajita/capacitor-biometric-auth/commit/f6118eb826a283cd35bbbc239b94580f76939db7)), closes [#61](https://github.com/aparajita/capacitor-biometric-auth/issues/61)
* enforce the lint rules that the ESLint config dropped ([c54533e](https://github.com/aparajita/capacitor-biometric-auth/commit/c54533e1edff638847e7eba2dd6dfa14f8c6384f))
* prevent an iOS Face ID crash and correct reported values ([b1e6d27](https://github.com/aparajita/capacitor-biometric-auth/commit/b1e6d27759332cec5402ca7f896f7f52b255a7d4))
* show an error page in the demo when the WebView is too old ([845f23c](https://github.com/aparajita/capacitor-biometric-auth/commit/845f23c7b234c0a3b405d47409aa82af75c2c988))

### Maintenance

* always use serena ([dbe4b0c](https://github.com/aparajita/capacitor-biometric-auth/commit/dbe4b0cb873495fafcdb333dc9298d38259b8131))
* clear the development dependency audit advisories ([2b5dab6](https://github.com/aparajita/capacitor-biometric-auth/commit/2b5dab6db1cef56a3536ddebdc9c692e5e141f20))
* consolidate READMEs ([a82aaea](https://github.com/aparajita/capacitor-biometric-auth/commit/a82aaea809fa4b5c8885b3825b2d170d832b053d))
* hoist shared config ([eb3b9f4](https://github.com/aparajita/capacitor-biometric-auth/commit/eb3b9f4999ad6427abda91bf9be06b464f343adb))
* install ionic cli locally, patch pnpm bug ([95d228a](https://github.com/aparajita/capacitor-biometric-auth/commit/95d228a2fa67080d2f011666d2851bf3b502aec5))
* ionic config can be shared ([207c310](https://github.com/aparajita/capacitor-biometric-auth/commit/207c3102abfadffd2025cd0249137b476e265662))
* lint ([5eeeb1a](https://github.com/aparajita/capacitor-biometric-auth/commit/5eeeb1a6df171abd204f7384d56497b2114c49e8))
* migration is done ([ff17996](https://github.com/aparajita/capacitor-biometric-auth/commit/ff1799661de819c985c03c0b3b81e14b202d98d7))
* missed a commit ([8775f15](https://github.com/aparajita/capacitor-biometric-auth/commit/8775f15440af5b19acde8e6046fef1d3723e6cb8))
* move lint rules that need no type info from ESLint to oxlint ([82317ed](https://github.com/aparajita/capacitor-biometric-auth/commit/82317ed0c72d76e6dfb7008a076a215f06c7f4d8))
* move pnpm settings to pnpm-workspace.yaml ([76368ab](https://github.com/aparajita/capacitor-biometric-auth/commit/76368ab85e583b6fa4653476dab87f433efce955))
* serena-agent updated ([118c246](https://github.com/aparajita/capacitor-biometric-auth/commit/118c2463530a0547233bb3dc1ad1107342f3e4b7))
* trim root CLAUDE.md, remove duplication with subdirectory files ([5f7cdd7](https://github.com/aparajita/capacitor-biometric-auth/commit/5f7cdd7c798e8eaf3acd563dadab473a9e58ac6c))
* update deps ([0d9998f](https://github.com/aparajita/capacitor-biometric-auth/commit/0d9998fc163817ce014e4abbf8e6b92b543e0eed))

### Docs

* correct the note on addResumeListener() ([e6959ad](https://github.com/aparajita/capacitor-biometric-auth/commit/e6959ad4ac392d6072edabb78d85a00bb35564a8))

### Refactoring

* give the enums shared with native code explicit values ([e69878f](https://github.com/aparajita/capacitor-biometric-auth/commit/e69878f5902356e3dfb4131ffb722a5a7c1b83c7))
* prefix the Android resource names ([42246cd](https://github.com/aparajita/capacitor-biometric-auth/commit/42246cdfdd2b3142d33b19b1adb8042432b0471f))
* remove mutable statics and dead code from the Android plugin ([db68e3c](https://github.com/aparajita/capacitor-biometric-auth/commit/db68e3c50eef39f05dca1e80da9bae14c7362b17))
* rename web-utils to biometry-names ([a07836c](https://github.com/aparajita/capacitor-biometric-auth/commit/a07836ccb64b324f383c85fadc894b99c115ddaa))

## [10.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v9.1.2...v10.0.0) (2026-02-09)


### ⚠ BREAKING CHANGES

* update to Capacitor 8, update other deps

### Features

* add SPM support ([79b472c](https://github.com/aparajita/capacitor-biometric-auth/commit/79b472c8bbd4a80b032a094c4eb1508939285a4a))
* update to Capacitor 8, update other deps ([6c71539](https://github.com/aparajita/capacitor-biometric-auth/commit/6c71539eb9dd54bb39202c37fee5ba72e0f352f6))


### Bug Fixes

* don’t lint before build ([f851f50](https://github.com/aparajita/capacitor-biometric-auth/commit/f851f50830cc19f65c750d1c64219881b3153345))
* ensure response is on the main thread ([a729e00](https://github.com/aparajita/capacitor-biometric-auth/commit/a729e0068af846b71487abb866fe0e149b9092ca))
* guard against NPE ([3f6a956](https://github.com/aparajita/capacitor-biometric-auth/commit/3f6a956c31b72b4be1386da29b8c8677a3aeb4ab))
* namespace was somehow changed in previous commit ([cdb8399](https://github.com/aparajita/capacitor-biometric-auth/commit/cdb83996602e973ef436f8dedb36d7c818d04b5c))
* update xcode project so it can build ([99ced6d](https://github.com/aparajita/capacitor-biometric-auth/commit/99ced6de54e309360880bd00317935ad46879080))
* use .js extension in imports ([10292e8](https://github.com/aparajita/capacitor-biometric-auth/commit/10292e8e9686ca0b59170043c7287c470a6c7ef5))

## [9.1.2](https://github.com/aparajita/capacitor-biometric-auth/compare/v9.1.1...v9.1.2) (2025-10-24)

## [9.1.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v9.1.0...v9.1.1) (2025-10-23)


### Bug Fixes

* add missing StatusBar config ([74fa45b](https://github.com/aparajita/capacitor-biometric-auth/commit/74fa45b7ff8e10faf094fa8405d2ba3eb63fcd83))

## [9.1.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v9.0.0...v9.1.0) (2025-10-23)


### Features

* modernize ([5b0d682](https://github.com/aparajita/capacitor-biometric-auth/commit/5b0d682a5207e9d19459537e76051357c4997bae))


### Bug Fixes

* don’t include gradle directory ([711f139](https://github.com/aparajita/capacitor-biometric-auth/commit/711f1396c07f1f7421a8a4f68c9a1d49668a2e72))

## [9.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v8.0.2...v9.0.0) (2025-04-24)


### ⚠ BREAKING CHANGES

* update docs for Capacitor 7 changes

### Bug Fixes

* capacitor 7 dependancy conflicts ([a15a777](https://github.com/aparajita/capacitor-biometric-auth/commit/a15a7777df768fc1d1ca8d85523b9f18906f06c2))
* capacitor 7 ios target deployment ([7741270](https://github.com/aparajita/capacitor-biometric-auth/commit/77412703bfb193cbda41fa880ee7885a2c69c5ef))


### Maintenance

* reinstalled all deps ([e372bd0](https://github.com/aparajita/capacitor-biometric-auth/commit/e372bd07c2d0003195e8fe70b66d1f366350fc24))
* update docs for Capacitor 7 changes ([38b5bbb](https://github.com/aparajita/capacitor-biometric-auth/commit/38b5bbbb3c6bfcca5de6bf8c8171d1782e884e0c))

## [8.0.2](https://github.com/aparajita/capacitor-biometric-auth/compare/v8.0.1...v8.0.2) (2024-07-17)


### Bug Fixes

* work around deprecation warning ([fd2cf27](https://github.com/aparajita/capacitor-biometric-auth/commit/fd2cf2790fc3ea5bd00c575dd9c82f6ed2f90c2f))


### Maintenance

* remove unused android dependencies ([5683338](https://github.com/aparajita/capacitor-biometric-auth/commit/56833384cb037e16ee6cc6df0cb77235b704100c))

## [8.0.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v8.0.0...v8.0.1) (2024-07-16)


### Maintenance

* update npm deps, remove unused android deps ([f9eeda8](https://github.com/aparajita/capacitor-biometric-auth/commit/f9eeda885d9807e248652c8e3e6c8d696f2175ef))

## [8.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v7.2.0...v8.0.0) (2024-04-22)


### ⚠ BREAKING CHANGES

* upgrade to Capacitor 6
* don’t throw when using web-only methods

### Features

* don’t throw when using web-only methods ([c4c6092](https://github.com/aparajita/capacitor-biometric-auth/commit/c4c60928d4f0db234be9bf5d17642d5ade8534c1))
* upgrade to Capacitor 6 ([7223f24](https://github.com/aparajita/capacitor-biometric-auth/commit/7223f24afb359543c6ce3e5e3ab4dfac5c20ca99))


### Maintenance

* clean up eslint rules ([dffed95](https://github.com/aparajita/capacitor-biometric-auth/commit/dffed957e19da4ad08a7f03953023938d7042634))
* skip type assertion rule ([35d3a61](https://github.com/aparajita/capacitor-biometric-auth/commit/35d3a61d0e1273376fd1db9d48b8009540afcc78))

## [7.2.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v7.1.1...v7.2.0) (2024-04-04)


### Features

* allow authenticate() before checkBiometry() ([7c4f9f9](https://github.com/aparajita/capacitor-biometric-auth/commit/7c4f9f984eb6cc6e3a0f7e051f8d471b6c760075)), closes [#18](https://github.com/aparajita/capacitor-biometric-auth/issues/18)


### Maintenance

* lint & format ([67ad6d3](https://github.com/aparajita/capacitor-biometric-auth/commit/67ad6d3a53bae59e4a66e6beeae0aad962d2aaa6))
* update deps ([764b06e](https://github.com/aparajita/capacitor-biometric-auth/commit/764b06e225c2e5b632501a1b4a89ccec680c75eb))


### Docs

* remove stray note ([0d317df](https://github.com/aparajita/capacitor-biometric-auth/commit/0d317dfe1304bb77706388e82529c1103c0205da))

## [7.1.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v7.1.0...v7.1.1) (2024-01-24)


### Bug Fixes

* check for null value ([e5ca3ec](https://github.com/aparajita/capacitor-biometric-auth/commit/e5ca3ec813bbf36b404e189078339f2bc4a290bb))


### Maintenance

* update deps ([b297e8a](https://github.com/aparajita/capacitor-biometric-auth/commit/b297e8a41717ddc0f53fa53920b61ffdba7179f4))

## [7.1.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v7.0.2...v7.1.0) (2024-01-10)


### Features

* add strong reason & code ([31bf47a](https://github.com/aparajita/capacitor-biometric-auth/commit/31bf47a9d6792a2969d78a30b85d206c78921b87))


### Maintenance

* update deps ([1bf41e2](https://github.com/aparajita/capacitor-biometric-auth/commit/1bf41e2ed7497a01f13d4c0b5bb57487747311bb))

## [7.0.2](https://github.com/aparajita/capacitor-biometric-auth/compare/v7.0.1...v7.0.2) (2024-01-04)


### Docs

* document Android limitation ([252a6df](https://github.com/aparajita/capacitor-biometric-auth/commit/252a6df1ae1ffd2337ee0096762c88cba4704c73))

## [7.0.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v7.0.0...v7.0.1) (2024-01-04)


### Bug Fixes

* biometryTypes is empty if biometryType.none ([445883c](https://github.com/aparajita/capacitor-biometric-auth/commit/445883cd44bf9f17d81e0406490e5301ebd4fc0e))

## [7.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v6.0.1...v7.0.0) (2024-01-01)


### ⚠ BREAKING CHANGES

* present device credentials immediately

### Features

* first pass at device security support ([cdcabd2](https://github.com/aparajita/capacitor-biometric-auth/commit/cdcabd2c255aea195d1adf43697de79dde3cc175))
* present device credentials immediately ([f1bbf83](https://github.com/aparajita/capacitor-biometric-auth/commit/f1bbf836a8669939e599a3a5bfc8290597ac495a))
* setBiometryType() can take an array ([39261cb](https://github.com/aparajita/capacitor-biometric-auth/commit/39261cbffc6ca5fbce4c44f3df50cd99161b4d07))
* strongBiometryIsAvailable & deviceIsSecure ([6cada04](https://github.com/aparajita/capacitor-biometric-auth/commit/6cada04c4936971a3295a3aa1725bdb308a808e7))


### Bug Fixes

* biometryTypes is empty of no biometry ([8b98a9c](https://github.com/aparajita/capacitor-biometric-auth/commit/8b98a9c8f17348a5f8239575dcc092caec7fee34))


### Maintenance

* remove unnecessary version check ([beb7ded](https://github.com/aparajita/capacitor-biometric-auth/commit/beb7ded0c9aa7c2b6c0f132b50ad6308cb25c825))
* update deps ([f64b77d](https://github.com/aparajita/capacitor-biometric-auth/commit/f64b77d309d7ea52822bc7c9e62c88cc2ce7b289))
* update deps ([119cb9d](https://github.com/aparajita/capacitor-biometric-auth/commit/119cb9d80ed6e99b89fef3d8c239d7efe3d8e09b))
* use androidx.biometric.BiometricManager ([e6049cb](https://github.com/aparajita/capacitor-biometric-auth/commit/e6049cb95b0228722fd247b93a6683647fb4df2e))
* various tweaks ([30f87e7](https://github.com/aparajita/capacitor-biometric-auth/commit/30f87e7d81de7cea259921228236e5bff8f60523))


### Docs

* various tweaks & clarifications ([4d6d754](https://github.com/aparajita/capacitor-biometric-auth/commit/4d6d754c859d62b13d81a8f18f44562c33102c0e))

## [6.0.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v6.0.0...v6.0.1) (2023-12-28)


### Bug Fixes

* throw code as BiometryError ([94b4234](https://github.com/aparajita/capacitor-biometric-auth/commit/94b42349891b3b74f5d128cef92f127a84ce65d0))


### Maintenance

* lint ([678a3c0](https://github.com/aparajita/capacitor-biometric-auth/commit/678a3c04d8cb19d7e5cb364deb97ec4f56c7b5c5))
* reinstalled packages ([becea9f](https://github.com/aparajita/capacitor-biometric-auth/commit/becea9fa33da107202cf7f7f5b07d70b9a214380))

## [6.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v5.2.1...v6.0.0) (2023-11-13)


### ⚠ BREAKING CHANGES

* authenticate() now throws a BiometryError instance, and BiometryError.code is typed as BiometryErrorType.

### Features

* throw BiometryError from authenticate ([6ff0be0](https://github.com/aparajita/capacitor-biometric-auth/commit/6ff0be081f19eb1ed93fb8ab81eb2ceba1444f8f))


### Maintenance

* update config ([d1f0abe](https://github.com/aparajita/capacitor-biometric-auth/commit/d1f0abe414f262abe58d5f690cbb511ae19abd93))
* update deps ([60f20c0](https://github.com/aparajita/capacitor-biometric-auth/commit/60f20c0c30503873e7defdef16e170eeb7675e19))
* update deps ([dae6ac1](https://github.com/aparajita/capacitor-biometric-auth/commit/dae6ac1bc38aec29155f3d5f088a4d20367fe016))


### Docs

* add examples, other improvements ([5264666](https://github.com/aparajita/capacitor-biometric-auth/commit/5264666beca91236c4b368ef9f00ea4bdd9c78bb))
* add section on NSFaceIDUsageDescription ([3620107](https://github.com/aparajita/capacitor-biometric-auth/commit/3620107a632f3a2ffef271365c9fa8328e756bcc))

## [5.2.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v5.2.0...v5.2.1) (2023-10-11)


### Bug Fixes

* check biometry before authenticating ([41b125b](https://github.com/aparajita/capacitor-biometric-auth/commit/41b125b20daa8e67020a72595c644e82380ec251))


### Maintenance

* update deps ([6d71d58](https://github.com/aparajita/capacitor-biometric-auth/commit/6d71d588b42f586115e32070c8853a5ce73d0294))

## [5.2.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v5.1.0...v5.2.0) (2023-10-05)


### Features

* add androidConfirmationRequired option ([95280d9](https://github.com/aparajita/capacitor-biometric-auth/commit/95280d918b64fe2ce8ba695fdcfe11952f53c57a))


### Maintenance

* prettier ([7efa43f](https://github.com/aparajita/capacitor-biometric-auth/commit/7efa43fb16e3b6d575a4488e4e6d38f63ce7d47c))

## [5.1.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v5.0.2...v5.1.0) (2023-09-30)


### Features

* capacitor 5 support ([ad65d2e](https://github.com/aparajita/capacitor-biometric-auth/commit/ad65d2eeeb3e51381d4feef546f7b04ee2a093cc))
* return all available biometry types ([348fe01](https://github.com/aparajita/capacitor-biometric-auth/commit/348fe01ba556b0fa0e8b1374d84fd4eece62d03c))


### Bug Fixes

* prefer face if fingerprint is also available ([8846fe8](https://github.com/aparajita/capacitor-biometric-auth/commit/8846fe886557a3dcb8ea54fc5db28f4da07c8fba))
* return empty code on success ([7573118](https://github.com/aparajita/capacitor-biometric-auth/commit/7573118901666a327fe954f636fe4bad434fac2b))
* specify prettier glob ([bae1b29](https://github.com/aparajita/capacitor-biometric-auth/commit/bae1b298215bf59ad1aef92ff49f26c1dd5a5d6a))


### Maintenance

* reformat ([2199461](https://github.com/aparajita/capacitor-biometric-auth/commit/2199461fd73c9905ac409d4b950538a6740b7954))
* typo ([15b6e1b](https://github.com/aparajita/capacitor-biometric-auth/commit/15b6e1b8153652bb2e6524951e99292104b97775))
* update deps ([fc67631](https://github.com/aparajita/capacitor-biometric-auth/commit/fc676313c70b5b2ba170eaac06cf4d0bca36e84f))
* update deps ([fef77dd](https://github.com/aparajita/capacitor-biometric-auth/commit/fef77dd184634d9aed86c8bd311ee0affaf55423))


### Docs

* document Android limitations ([bdec858](https://github.com/aparajita/capacitor-biometric-auth/commit/bdec858922dbe6d411e596042d5281fce3beab57))

## [5.0.2](https://github.com/aparajita/capacitor-biometric-auth/compare/v5.0.1...v5.0.2) (2023-06-21)


### Bug Fixes

* lint native code ([f83bb76](https://github.com/aparajita/capacitor-biometric-auth/commit/f83bb7621effc1a1d8c41bac18e3b6294a47323b))


### Maintenance

* remove unused file refs ([3850666](https://github.com/aparajita/capacitor-biometric-auth/commit/3850666f1a854639dce5c78e38340df2b45198fc))
* update deps ([09e32b8](https://github.com/aparajita/capacitor-biometric-auth/commit/09e32b8a50c54a23101680a130508db11487f2a9))

## [5.0.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v5.0.0...v5.0.1) (2023-06-15)


### Maintenance

* update README ([ecacdd9](https://github.com/aparajita/capacitor-biometric-auth/commit/ecacdd908442a92a6a91aea988dd49ddf88b8999))

## [5.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v4.0.0...v5.0.0) (2023-06-15)


### ⚠ BREAKING CHANGES

* The plugin now requires Capacitor 5.

### Features

* upgrade to Capacitor 5 ([a410458](https://github.com/aparajita/capacitor-biometric-auth/commit/a410458c12055774e549df346774c02cfe796d7c))


### Docs

* mention .code ([b116d18](https://github.com/aparajita/capacitor-biometric-auth/commit/b116d1821b3a472bd95610995a7769bb865f28d0))


### Maintenance

* don’t log name + version at startup ([ec2eb08](https://github.com/aparajita/capacitor-biometric-auth/commit/ec2eb086ddad5f70550f5d0861fb27b8c4648e01))
* prettier format change ([7e3c1f1](https://github.com/aparajita/capacitor-biometric-auth/commit/7e3c1f1075352737c75ed9146f395cf0458389ca))
* remove unused stuff ([68ab6b1](https://github.com/aparajita/capacitor-biometric-auth/commit/68ab6b1e6df958dc2cb4f975c4552c981f55134d))
* update deps, upgrade to Capacitor 5 ([584c966](https://github.com/aparajita/capacitor-biometric-auth/commit/584c9667091e6a0c9f8e82e8fbff2297a067e90b))
* updates to dev environment ([ae163e4](https://github.com/aparajita/capacitor-biometric-auth/commit/ae163e4135aa2dcc9ff0db7f678238e5e14ba610))

## [4.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.1.4...v4.0.0) (2023-03-31)


### ⚠ BREAKING CHANGES

* BiometryErrorType has changed from a numeric enum to a string enum.

### Features

* convert enum to string, add .none as a key ([4f179a8](https://github.com/aparajita/capacitor-biometric-auth/commit/4f179a89ae82163895bd7dbcda0ff069a726182b))
* return error code from checkBiometry() ([5e3c012](https://github.com/aparajita/capacitor-biometric-auth/commit/5e3c012727bd17689d5282d1c74b71807a23cea6))


### Maintenance

* update deps ([69819ae](https://github.com/aparajita/capacitor-biometric-auth/commit/69819ae05f59e3b17d782cd83c4d35bf82736478))

### [3.1.4](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.1.3...v3.1.4) (2022-10-24)


### Bug Fixes

* remove unused style, fixes [#4](https://github.com/aparajita/capacitor-biometric-auth/issues/4) ([81f0951](https://github.com/aparajita/capacitor-biometric-auth/commit/81f0951f3f8166da8a67c1dc5fa605dcebabc5e4))


### Maintenance

* not sure how this got there ([d6808ed](https://github.com/aparajita/capacitor-biometric-auth/commit/d6808ed06c3637068fead99d220db210bc3db145))
* remove unused resources, fix typo ([492bb22](https://github.com/aparajita/capacitor-biometric-auth/commit/492bb22f12829531b069f1af6754e93cb1d04642))


### Docs

* clarify failed attempt limit ([9ea721e](https://github.com/aparajita/capacitor-biometric-auth/commit/9ea721ebc03599bf5ca197b7fddc9b62d0b4479e))

### [3.1.3](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.1.2...v3.1.3) (2022-08-12)


### Bug Fixes

* remove test code ([e98deff](https://github.com/aparajita/capacitor-biometric-auth/commit/e98defff93c6c57049f595b89876ed3226743c93))

### [3.1.2](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.1.1...v3.1.2) (2022-08-12)


### Maintenance

* more explicit naming ([df00cbb](https://github.com/aparajita/capacitor-biometric-auth/commit/df00cbbd79a968927f835872610903c5c0fa860b))
* remove all traces of ultra-runner ([af5a384](https://github.com/aparajita/capacitor-biometric-auth/commit/af5a384204823b77351b8db19a5bcf48f2e35734))


### Refactoring

* patch native methods in constructor ([3a1184f](https://github.com/aparajita/capacitor-biometric-auth/commit/3a1184f671059601162a0ede64aab659c1485269))

### [3.1.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.1.0...v3.1.1) (2022-08-10)


### Bug Fixes

* tslib is no longer necessary ([abb4cf0](https://github.com/aparajita/capacitor-biometric-auth/commit/abb4cf082f04d0643e061ebb0e2ccf50b7bcd230))

## [3.1.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.0.2...v3.1.0) (2022-08-10)


### Features

* don’t use native-decorator, lazy load ([4a03a0d](https://github.com/aparajita/capacitor-biometric-auth/commit/4a03a0d8fce40c316a60ee70e9d9e39aa2ae838c))


### Maintenance

* ditch ultra-runner, use pre/post scripts ([184ffe0](https://github.com/aparajita/capacitor-biometric-auth/commit/184ffe06996225c237b2e312b78424eb86e34981))

### [3.0.2](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.0.1...v3.0.2) (2022-08-06)


### Bug Fixes

* export original instance, not registered ([6c1298b](https://github.com/aparajita/capacitor-biometric-auth/commit/6c1298b605fd27746a3e6149f37190a97efa61b3))


### Maintenance

* add missing ignore ([729913a](https://github.com/aparajita/capacitor-biometric-auth/commit/729913ad8bfd220be62433705b4f554785ec4ccb))
* build system tweaks ([f5835c1](https://github.com/aparajita/capacitor-biometric-auth/commit/f5835c167122db05b8958e42e3e55abcff722b11))

### [3.0.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v3.0.0...v3.0.1) (2022-08-04)


### Bug Fixes

* oops, wrong name ([77fb52e](https://github.com/aparajita/capacitor-biometric-auth/commit/77fb52e2f2d3320c73d8bcae9d8700f542d72488))


### Maintenance

* be brave, just do it ([4ab5082](https://github.com/aparajita/capacitor-biometric-auth/commit/4ab5082511736052b97f535cb99ce9034132cbd9))
* prettify after docgen ([f904eae](https://github.com/aparajita/capacitor-biometric-auth/commit/f904eaee7af31a2b38a5b2b0c6030736032607b1))
* update screen recordings ([63ad658](https://github.com/aparajita/capacitor-biometric-auth/commit/63ad658228d7ad9fafdb539eea8d9517c01b899a))

## [3.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.8...v3.0.0) (2022-08-04)


### ⚠ BREAKING CHANGES

* Capacitor 4 is now required.
* `androidMaxAttempts` is no longer supported, the plugin now relies on system limits.

### Features

* rely only on system limits ([b502005](https://github.com/aparajita/capacitor-biometric-auth/commit/b502005e14b50d9f28ba852917ec6736ebec5da4))


### Refactoring

* new build system ([c7677a1](https://github.com/aparajita/capacitor-biometric-auth/commit/c7677a197b82aa2ce02318d7014e2cc38f262dd2))
* rename ([35d819d](https://github.com/aparajita/capacitor-biometric-auth/commit/35d819d716d81a40f037353a4f66b605d6f22eb8))
* upgrade to Capacitor 4 ([684c987](https://github.com/aparajita/capacitor-biometric-auth/commit/684c9878d01489ffc961fa90bc00d6a4fcddc31d))

### [2.0.8](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.7...v2.0.8) (2022-07-25)


### Bug Fixes

* don’t import from package.json ([7744424](https://github.com/aparajita/capacitor-biometric-auth/commit/7744424fa09e1b259e7ece67b4e0724484e9e59a))


### Maintenance

* fix bundle identifier ([f347e8b](https://github.com/aparajita/capacitor-biometric-auth/commit/f347e8b19341a1497a482ebebcfe5566014654c0))
* fix command ([5673363](https://github.com/aparajita/capacitor-biometric-auth/commit/5673363082920ca9a39a0f28f8437f899b14a1e8))
* update deps ([0f9b0f3](https://github.com/aparajita/capacitor-biometric-auth/commit/0f9b0f34f01e5c5795f68004fab2802c91606bc3))


### Docs

* tweak ([2cf0dc2](https://github.com/aparajita/capacitor-biometric-auth/commit/2cf0dc236109b63ac0a33811d64753f90027211b))

### [2.0.7](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.6...v2.0.7) (2022-07-19)


### Maintenance

* let eslint handle this ([8a7e90e](https://github.com/aparajita/capacitor-biometric-auth/commit/8a7e90e756d5cea9738a948f339754a54be05552))
* reorganize build scripts ([b8ddacb](https://github.com/aparajita/capacitor-biometric-auth/commit/b8ddacba9c8d7f989686a441b8167086486e8f65))
* update release scripts ([e25bb4b](https://github.com/aparajita/capacitor-biometric-auth/commit/e25bb4b10344626d1f3506fc832989c93aa8313f))
* updates deps ([7805fe5](https://github.com/aparajita/capacitor-biometric-auth/commit/7805fe5c093b8cfe40525cafac918d49086a1956))

### [2.0.6](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.5...v2.0.6) (2022-07-14)


### Docs

* remove unnecessary jsdoc ([6be9e0a](https://github.com/aparajita/capacitor-biometric-auth/commit/6be9e0a773f0941313df7a540795efbfbbc66a92))
* update to describe change to androidMaxAttempts ([e9aab77](https://github.com/aparajita/capacitor-biometric-auth/commit/e9aab77e38fd3c70c468688c50204d7d01e58be6))
* update to describe change to androidMaxAttempts ([3be919e](https://github.com/aparajita/capacitor-biometric-auth/commit/3be919e13fc45bd6e4d3a8ac125abe26c268d063))


### Maintenance

* change java indent to 2 ([9b819e4](https://github.com/aparajita/capacitor-biometric-auth/commit/9b819e4bd9ca39828eb598a0e61ca0e31efd8385))
* might as well check code here ([4cad0c4](https://github.com/aparajita/capacitor-biometric-auth/commit/4cad0c417be1dbdb3d22e25566fbe3dac1f43efc))
* never hurts to cache eslint ([d0baa8b](https://github.com/aparajita/capacitor-biometric-auth/commit/d0baa8b89146b72b21bda01857e55d9f351d6165))
* remove unnecessary disable ([82eac79](https://github.com/aparajita/capacitor-biometric-auth/commit/82eac798f51c4cf386d0d32c40218fbd286348bf))
* script updates ([a63b7c7](https://github.com/aparajita/capacitor-biometric-auth/commit/a63b7c74c5909503034478878bfe8396f4173654))
* update deps ([12bdaab](https://github.com/aparajita/capacitor-biometric-auth/commit/12bdaab7e46df256bd799849ab28daacb138ba6b))
* update target version ([a5f8067](https://github.com/aparajita/capacitor-biometric-auth/commit/a5f806774feb11df9eb23bb67d7615f241986a51))

### [2.0.5](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.4...v2.0.5) (2022-07-05)


### Bug Fixes

* give up when maxAttempts is reached ([09ee75b](https://github.com/aparajita/capacitor-biometric-auth/commit/09ee75b807e90f0a52a22de08704cb2d80a241e6))

### [2.0.4](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.3...v2.0.4) (2022-07-04)


### Bug Fixes

* update to fixed native-decorator ([9c1c5f7](https://github.com/aparajita/capacitor-biometric-auth/commit/9c1c5f777e08df8230bf1eb0fadaf1b149fd8bc7))


### Docs

* add demo videos ([11ba830](https://github.com/aparajita/capacitor-biometric-auth/commit/11ba830b0aec86b1d81ee41003e59b761a2ffcc3))
* add demo videos ([1e8c63e](https://github.com/aparajita/capacitor-biometric-auth/commit/1e8c63edd6d150dae8281528fe2d7d7cd7b574d5))


### Maintenance

* add missing extension ([7b83029](https://github.com/aparajita/capacitor-biometric-auth/commit/7b830298e46c4350a360f5ab9a07b06ca5352459))
* don't need .gitattributes ([c076dc8](https://github.com/aparajita/capacitor-biometric-auth/commit/c076dc89cded17ce0544777f66f87d07776f49a0))
* update deps ([9ecffac](https://github.com/aparajita/capacitor-biometric-auth/commit/9ecffac20eb8b101daa3668c59a885048622a8b3))
* update deps ([608028d](https://github.com/aparajita/capacitor-biometric-auth/commit/608028d636cdbab16e61a512f004511469d97b25))
* videos are stored on github ([e688790](https://github.com/aparajita/capacitor-biometric-auth/commit/e688790224003604c2c8515714b9e74c4531ee7e))

### [2.0.3](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.2...v2.0.3) (2022-07-02)


### Maintenance

* update deps ([045987a](https://github.com/aparajita/capacitor-biometric-auth/commit/045987a9600fcd29b02a1ac37ef342135e4e5d9c))


### Docs

* add npm version badge ([1a34357](https://github.com/aparajita/capacitor-biometric-auth/commit/1a34357888568b89d69c38dc965cbb9857992673))

### [2.0.2](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.1...v2.0.2) (2022-07-02)


### Bug Fixes

* can’t get version statically ([e7068cf](https://github.com/aparajita/capacitor-biometric-auth/commit/e7068cf84c6f9c1b8bc6ccad55c3fc2109e5f7a7))


### Maintenance

* rework release scripts ([ab4442d](https://github.com/aparajita/capacitor-biometric-auth/commit/ab4442dcf8d7a3d401f4ea64e30a8bfb934a12c9))
* update deps ([c0a9921](https://github.com/aparajita/capacitor-biometric-auth/commit/c0a99213aa8902c3f2fd38e136d52b38ad9a4df0))

### [2.0.1](https://github.com/aparajita/capacitor-biometric-auth/compare/v2.0.0...v2.0.1) (2022-07-02)


### Features

* log plugin name & version ([db2e3f1](https://github.com/aparajita/capacitor-biometric-auth/commit/db2e3f18ce15ccca5c8067e03328a431af934164))


### Maintenance

* lint ([3452ef7](https://github.com/aparajita/capacitor-biometric-auth/commit/3452ef702d0608ab7e4793348af1c5a978b6a1b0))
* rework scripts for conditional source maps ([d9cab0a](https://github.com/aparajita/capacitor-biometric-auth/commit/d9cab0aef7f2afe11a62fd3d842a5ea508db144a))
* update deps ([d6d8728](https://github.com/aparajita/capacitor-biometric-auth/commit/d6d8728f6fdbdb36e2f8a22db61c8273cc337b68))

## [2.0.0](https://github.com/aparajita/capacitor-biometric-auth/compare/v1.0.7...v2.0.0) (2022-07-01)


### ⚠ BREAKING CHANGES

* upgrade to Capacitor 3, callback support

### Features

* upgrade to Capacitor 3, callback support ([4177317](https://github.com/aparajita/capacitor-biometric-auth/commit/417731737d6a38e031b1ddff88a81d4cb71a994b))


### Maintenance

* add missing ignores ([81da849](https://github.com/aparajita/capacitor-biometric-auth/commit/81da8490ab6caf17ad345fb1243a8568b9f42c15))
* format with 2 space indent (google std) ([ca1fba3](https://github.com/aparajita/capacitor-biometric-auth/commit/ca1fba3a0903911527a54c4c7e8c390629d3717f))
* parserOptions not necessary with latest eslint ([aeae681](https://github.com/aparajita/capacitor-biometric-auth/commit/aeae6816efc254d39b1fbd6f63fe0fbe3351f3b3))
* renamed class ([0c5c3b2](https://github.com/aparajita/capacitor-biometric-auth/commit/0c5c3b23f4e3e3dbe82a7fdf94de27d3ce05f980))
* update config files ([f75f0d3](https://github.com/aparajita/capacitor-biometric-auth/commit/f75f0d36fcc2b914e60b799bf1ba2a2f1b12ead8))
* upgrade dev environment ([f675f29](https://github.com/aparajita/capacitor-biometric-auth/commit/f675f29d2f957ae79c9115a4cc250b82aa055b12))

### [1.0.7](https://github.com/aparajita/capacitor-biometric-auth/compare/v1.0.6...v1.0.7) (2021-04-02)


### Maintenance

* eliminate unnecessary stuff in the package ([3aaa594](https://github.com/aparajita/capacitor-biometric-auth/commit/3aaa594541ec6ece3d2c1b3e184014c0741b0070))

### [1.0.6](https://github.com/aparajita/capacitor-biometric-auth/compare/v1.0.5...v1.0.6) (2021-04-01)


### Maintenance

* fix license ([9852042](https://github.com/aparajita/capacitor-biometric-auth/commit/9852042678248de14adeab9ad4da7ef9ffa1310c))

### [1.0.5](https://github.com/aparajita/capacitor-biometric-auth/compare/v1.0.4...v1.0.5) (2021-04-01)


### Maintenance

* fix link ([4609b1d](https://github.com/aparajita/capacitor-biometric-auth/commit/4609b1d977b2507f833d0da0fb8b35615408357c))
* fix urls ([19954c0](https://github.com/aparajita/capacitor-biometric-auth/commit/19954c05373792bf86cbdbbb00a3f15252bde274))

### [1.0.4](https://github.com/aparajita/capacitor-biometric-auth/compare/v1.0.3...v1.0.4) (2021-03-31)


### Maintenance

* add license ([938b24f](https://github.com/aparajita/capacitor-biometric-auth/commit/938b24f9e3e551101297acc8be96c5ab00f710e1))
* add push script ([6069525](https://github.com/aparajita/capacitor-biometric-auth/commit/6069525d84e319e54d0d62bc2b73c216aa7ac245))

### [1.0.3](https://github.com/aparajita/capacitor-biometric-auth/compare/v1.0.2...v1.0.3) (2021-03-31)


### Maintenance

* fix urls ([eed2a14](https://github.com/aparajita/capacitor-biometric-auth/commit/eed2a147b76cc7718d27a3c2464584cd4c95db63))

### [1.0.2](https://github.com/willsub/ws-capacitor-biometric-auth/compare/v1.0.1...v1.0.2) (2021-03-31)


### Bug Fixes

* change target to transform optional chaining ([f278127](https://github.com/willsub/ws-capacitor-biometric-auth/commit/f278127247bbb7881fe93dee889193b6fd641966))
* deps in the wrong place ([0746a21](https://github.com/willsub/ws-capacitor-biometric-auth/commit/0746a21c1a5a8a89d5e84544de13295719797171))

### [1.0.1](https://github.com/willsub/ws-capacitor-biometric-auth/compare/v1.0.0...v1.0.1) (2021-03-29)


### Features

* add docs ([dd96a67](https://github.com/willsub/ws-capacitor-biometric-auth/commit/dd96a673edeb8d9362bdde908698e45428426919))


### Bug Fixes

* options might be undefined ([8e66f7e](https://github.com/willsub/ws-capacitor-biometric-auth/commit/8e66f7ea6b77916194106f8687156585504da250))


### Maintenance

* always use strict mode ([b8fa32a](https://github.com/willsub/ws-capacitor-biometric-auth/commit/b8fa32ac3fba8f20506e0c645acbc17a1cbb1ac8))
* clean up loose ends ([876561c](https://github.com/willsub/ws-capacitor-biometric-auth/commit/876561c1ac8f4b51d47307f67c5d9ecf235ac71a))
* lint ([1780d90](https://github.com/willsub/ws-capacitor-biometric-auth/commit/1780d9017e803a3eed5855f5e51813a6d11ec81c))
* rename package ([b2cf9dd](https://github.com/willsub/ws-capacitor-biometric-auth/commit/b2cf9dd21c1fa838103353a5ee780ee5ac135621))
* update deps ([9edbd18](https://github.com/willsub/ws-capacitor-biometric-auth/commit/9edbd18202c3e553a94561a5d05c1528cacc1464))
* update scripts ([2f1f5be](https://github.com/willsub/ws-capacitor-biometric-auth/commit/2f1f5bee235b5b4767622c3570cdd6a5de20f637))
* **deps:** updated ([c753fa3](https://github.com/willsub/ws-capacitor-biometric-auth/commit/c753fa32dbcbeb3bc601b261c675e071d7733c01))
