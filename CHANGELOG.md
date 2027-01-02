# Changelog

## [1.135.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.134.3...v1.135.0) (2027-01-02)


### Features

* **api:** list, attach and detach the customers of a discount, with discounts().customers() ([6171d76](https://github.com/dodopayments/dodopayments-kotlin/commit/6171d7695934475eb59e4eaf4842df918bd37719))
* **client:** DodoPaymentsServiceException has code(), the error code of the API, for example PREVIOUS_PAYMENT_PENDING. It is null when the response has none ([6171d76](https://github.com/dodopayments/dodopayments-kotlin/commit/6171d7695934475eb59e4eaf4842df918bd37719))


### Bug Fixes

* **docs:** the samples in the README compile, and CI checks them ([6171d76](https://github.com/dodopayments/dodopayments-kotlin/commit/6171d7695934475eb59e4eaf4842df918bd37719))

## [1.134.3](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.134.2...v1.134.3) (2027-01-01)


### Bug Fixes

* **client:** an empty ID, "." and ".." in a path throw IllegalStateException before a request is sent ([9a1c3cf](https://github.com/dodopayments/dodopayments-kotlin/commit/9a1c3cf2fd0632a9f23a233e13dc160cabdf58f6))
* **client:** the coroutine client no longer blocks its thread, and a cancelled call ends at once. It reads responses on up to 64 threads of its own ([9a1c3cf](https://github.com/dodopayments/dodopayments-kotlin/commit/9a1c3cf2fd0632a9f23a233e13dc160cabdf58f6))
* **client:** the text form of Headers and UnwrapWebhookParams no longer contains keys and tokens ([9a1c3cf](https://github.com/dodopayments/dodopayments-kotlin/commit/9a1c3cf2fd0632a9f23a233e13dc160cabdf58f6))
* **client:** use a Retry-After header only from 0 to 60 seconds, and the normal back-off otherwise ([9a1c3cf](https://github.com/dodopayments/dodopayments-kotlin/commit/9a1c3cf2fd0632a9f23a233e13dc160cabdf58f6))
* **client:** with workload identity, a request that is sent again after a 401 keeps its idempotency key ([9a1c3cf](https://github.com/dodopayments/dodopayments-kotlin/commit/9a1c3cf2fd0632a9f23a233e13dc160cabdf58f6))
* **webhooks:** a webhook key that is not valid throws DodoPaymentsWebhookException. Code that catches IllegalArgumentException for this must change ([9a1c3cf](https://github.com/dodopayments/dodopayments-kotlin/commit/9a1c3cf2fd0632a9f23a233e13dc160cabdf58f6))
* **webhooks:** unwrap accepts a signature header that a proxy split or joined with commas ([9a1c3cf](https://github.com/dodopayments/dodopayments-kotlin/commit/9a1c3cf2fd0632a9f23a233e13dc160cabdf58f6))

## [1.134.2](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.134.1...v1.134.2) (2027-01-01)


### Bug Fixes

* **deps:** declare kotlinx-coroutines-core as an api dependency, because the public API uses it ([1c6f102](https://github.com/dodopayments/dodopayments-kotlin/commit/1c6f102ca8db2c159507ec853659e9ce5441e200))
* **deps:** update Jackson to 2.23.1, which has security fixes, OkHttp to 5.5.1 and standardwebhooks to 1.3.0 ([1c6f102](https://github.com/dodopayments/dodopayments-kotlin/commit/1c6f102ca8db2c159507ec853659e9ce5441e200))
* keep the original read error as the cause of an invalid data exception ([1c6f102](https://github.com/dodopayments/dodopayments-kotlin/commit/1c6f102ca8db2c159507ec853659e9ce5441e200))

## [1.134.1](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.134.0...v1.134.1) (2027-01-01)


### Bug Fixes

* **webhooks:** unwrap(UnwrapWebhookParams) always verifies the signature, and throws when the headers or the key are missing or empty. Use unwrap(String) to read an event without the check ([d35651a](https://github.com/dodopayments/dodopayments-kotlin/commit/d35651a80d26a5a67c3de8b451e7dfb5318977ba))


### Documentation

* name security@dodopayments.com in SECURITY.md ([d35651a](https://github.com/dodopayments/dodopayments-kotlin/commit/d35651a80d26a5a67c3de8b451e7dfb5318977ba))

## [1.134.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.133.0...v1.134.0) (2026-12-31)


### Features

* **api:** trial dates on subscriptions, dispute list filters and network details, Google Pay button style; sync spec to prod 1.129.15 ([de1dc3b](https://github.com/dodopayments/dodopayments-kotlin/commit/de1dc3beecb2eff3fdf29431ea935874faf0bdef))

## [1.133.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.132.0...v1.133.0) (2026-12-31)


### Features

* **api:** dispute challenge, accept and evidences; stop auto-pagination from skipping the second page ([9ff74fb](https://github.com/dodopayments/dodopayments-kotlin/commit/9ff74fb2c506916fc756e11a9857b8a53557cc65))


### Bug Fixes

* **java,kotlin:** format the re-sealed WebhookPayload.kt so lintKotlin passes ([fd731b7](https://github.com/dodopayments/dodopayments-kotlin/commit/fd731b741cf68f777b86a6a7ec35a6c9d66d6752))
* **java,kotlin:** format the re-sealed WebhookPayload.kt so lintKotlin passes ([939bb6d](https://github.com/dodopayments/dodopayments-kotlin/commit/939bb6dd7fe60f88490f03e6d251bc85aef1f9d5))

## [1.132.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.131.0...v1.132.0) (2026-12-21)


### Features

* **api:** list search, sort and filters, dispute and refund fees; sync spec to prod 1.128.10 ([e87a15b](https://github.com/dodopayments/dodopayments-kotlin/commit/e87a15b908c972abe8ada8e579b36234bb9c1020))
* **api:** list search, sort and filters, dispute and refund fees; sync spec to prod 1.128.10 ([90eeed0](https://github.com/dodopayments/dodopayments-kotlin/commit/90eeed0186d4d15d16cf476981615196ffbf0093))

## [1.131.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.130.0...v1.131.0) (2026-12-18)


### Features

* **api:** credit auto top-up, manual entitlement grants and usage thresholds; sync spec to prod 1.128.8 ([dad1057](https://github.com/dodopayments/dodopayments-kotlin/commit/dad10574e4a975494738206ef88377c374baaeda))

## [1.130.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.129.0...v1.130.0) (2026-12-13)


### Features

* expose GET /me as client.me.retrieve() ([3a1ec02](https://github.com/dodopayments/dodopayments-kotlin/commit/3a1ec02e9dc5571d86c3b9abe043888b156a369e))
* expose GET /me as client.me.retrieve() ([540efaf](https://github.com/dodopayments/dodopayments-kotlin/commit/540efaf732f8da1ca053e9fe45469f1c9c0f7fd5))

## [1.129.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.128.0...v1.129.0) (2026-12-08)


### Features

* **api:** audit logs, catalog translations, brand policies and Ethoca refunds; sync spec to prod 1.127.24 ([85f723e](https://github.com/dodopayments/dodopayments-kotlin/commit/85f723eaf5aa32b5a92b0475826abf9919fd0fcb))
* **api:** audit logs, catalog translations, brand policies and Ethoca refunds; sync spec to prod 1.127.24 ([4f2f25a](https://github.com/dodopayments/dodopayments-kotlin/commit/4f2f25a34791ab88480eca3fd492ddf4dd6ed018))


### Bug Fixes

* seal php/csharp/terraform review fixes; send list query filters as repeated keys ([#27](https://github.com/dodopayments/dodopayments-kotlin/issues/27)) ([85a1a4c](https://github.com/dodopayments/dodopayments-kotlin/commit/85a1a4cfe5b322fd379065b8ec2a623a8a1bf69d))
* seal php/csharp/terraform review fixes; send list query filters as repeated keys ([#27](https://github.com/dodopayments/dodopayments-kotlin/issues/27)) ([7d94161](https://github.com/dodopayments/dodopayments-kotlin/commit/7d94161e4edfc5c9d1bb64c53d14872d8dffbac6))

## [1.128.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.127.2...v1.128.0) (2026-12-08)


### Features

* **client:** send an X-Idempotency-Key with each call that is not a GET ([fb04f0b](https://github.com/dodopayments/dodopayments-kotlin/commit/fb04f0be1122b3b2aea27f78c2373dd3ea557bb4))
* **client:** send an X-Idempotency-Key with each call that is not a GET ([6827bce](https://github.com/dodopayments/dodopayments-kotlin/commit/6827bce18105ddef9fa114afac03c8931855b736))

## [1.127.2](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.127.1...v1.127.2) (2026-11-16)


### Chores

* **build:** remove the Maven Central publish settings and show the JitPack badge ([3f3a579](https://github.com/dodopayments/dodopayments-kotlin/commit/3f3a57924b4dee2ced1c1c921f30e8402957e6ac))
* **build:** remove the Maven Central publish settings and show the JitPack badge ([831905b](https://github.com/dodopayments/dodopayments-kotlin/commit/831905b224a48b0b74e8ba8c91e4e12da4a8d1e0))


### Documentation

* **readme:** remove the javadoc.io badge and link ([fc9e292](https://github.com/dodopayments/dodopayments-kotlin/commit/fc9e292d4873fc4c7e63583cfa510bae73faa416))
* **readme:** use the generated JitPack note ([c7b46a2](https://github.com/dodopayments/dodopayments-kotlin/commit/c7b46a2c76280f1034e573a929be4aa3574db39e))

## [1.127.1](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.127.0...v1.127.1) (2026-11-16)


### Bug Fixes

* **build:** check that the downloaded JitPack JAR files are complete ([c1a9908](https://github.com/dodopayments/dodopayments-kotlin/commit/c1a990877e5699e445d7851b442c713c453637c1))
* **build:** distribute the SDK on JitPack instead of Maven Central ([c20da2f](https://github.com/dodopayments/dodopayments-kotlin/commit/c20da2fa185b500e2b510fdbe12b0565f2741494))
* **build:** distribute the SDK on JitPack instead of Maven Central ([fc2f774](https://github.com/dodopayments/dodopayments-kotlin/commit/fc2f7743ac6ff42a5a3e8d5503946f2752eab91f))
* **build:** publish an empty javadoc JAR in the JitPack build ([b850e44](https://github.com/dodopayments/dodopayments-kotlin/commit/b850e44acef51055999b7b32e15015639a92c64c))

## [1.127.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.126.0...v1.127.0) (2026-11-16)


### Features

* **api:** trial subscriptions and app installation settings; sync spec to prod 1.124.0 ([557cc1d](https://github.com/dodopayments/dodopayments-kotlin/commit/557cc1d6d0cb5b90019e9b1ea32e2e36a5f289c3))
* **api:** trial subscriptions and app installation settings; sync spec to prod 1.124.0 ([7c66033](https://github.com/dodopayments/dodopayments-kotlin/commit/7c660332a29c3f86cbcdaa256ee6063d352a26eb))

## [1.126.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.125.0...v1.126.0) (2026-11-10)


### Features

* **api:** billing invoices and upcoming invoice; sync spec to prod 1.122.7 ([fd76ca6](https://github.com/dodopayments/dodopayments-kotlin/commit/fd76ca684ae511c4f2090eeee9086da69314a171))
* **api:** billing invoices and upcoming invoice; sync spec to prod 1.122.7 ([2650adf](https://github.com/dodopayments/dodopayments-kotlin/commit/2650adf8c8e6bc423678fdd7cdabdd7d2da64a62))
* **api:** regenerate SDK from latest OpenAPI spec ([8a095c4](https://github.com/dodopayments/dodopayments-kotlin/commit/8a095c4f4694f55f73cc9e4cd748a89d140d5844))
* **api:** regenerate SDK from latest OpenAPI spec ([ae2a63a](https://github.com/dodopayments/dodopayments-kotlin/commit/ae2a63a565bad766f6008c1df4415c2434ebbda8))

## [1.125.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.124.0...v1.125.0) (2026-10-28)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([92fc06e](https://github.com/dodopayments/dodopayments-kotlin/commit/92fc06eeca6e6ad6216c8bcab02b186136e0846f))
* **api:** regenerate SDK from latest OpenAPI spec ([bd0f129](https://github.com/dodopayments/dodopayments-kotlin/commit/bd0f129c29d83952edb327f2ee1c381af3af1f8e))

## [1.124.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.123.1...v1.124.0) (2026-10-28)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([7ce9355](https://github.com/dodopayments/dodopayments-kotlin/commit/7ce93559ede7b5b2ac1abc582789bd8fc532379e))
* **api:** regenerate SDK from latest OpenAPI spec ([1920f93](https://github.com/dodopayments/dodopayments-kotlin/commit/1920f93cc026bd32f06a5cf5e8f42b18cffe50ca))
* **api:** regenerate SDK from latest OpenAPI spec ([2c8e383](https://github.com/dodopayments/dodopayments-kotlin/commit/2c8e383becba814eb3faed809a44fce482c62582))

## [1.123.1](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.123.0...v1.123.1) (2026-10-25)


### Chores

* sync generated version strings with the latest release ([e9521dc](https://github.com/dodopayments/dodopayments-kotlin/commit/e9521dc6737e409d7b43eb88653f3acc96f73b9b))
* sync generated version strings with the latest release ([160cdf8](https://github.com/dodopayments/dodopayments-kotlin/commit/160cdf8edd7741e62e483ce9a65504301992dcb8))

## [1.123.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.122.0...v1.123.0) (2026-10-24)


### Features

* **api:** translations and locales, addon delete/unarchive, meter update, 3DS payment details ([ea2536b](https://github.com/dodopayments/dodopayments-kotlin/commit/ea2536b9cd856da480fad7f19038e3e31038b299))
* **api:** translations and locales, addon delete/unarchive, meter update, 3DS payment details ([72ac5c4](https://github.com/dodopayments/dodopayments-kotlin/commit/72ac5c47c9bcb8ed61023f3c8e547fcd8ac94832))

## [1.122.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.121.0...v1.122.0) (2026-10-21)


### Features

* **api:** payment charge type, usage flag and card details, signed invoice link tokens ([bd9f7fa](https://github.com/dodopayments/dodopayments-kotlin/commit/bd9f7fa5c148a88321978ac04f73d33788316ca2))
* **api:** payment charge type, usage flag and card details, signed invoice link tokens ([1c17e28](https://github.com/dodopayments/dodopayments-kotlin/commit/1c17e28dffaf3dd75172819a74ca5ad21d8428b5))

## [1.121.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.120.4...v1.121.0) (2026-10-14)


### Features

* **api:** payment service periods, retry attempts and subscription renewal payment_id ([111f804](https://github.com/dodopayments/dodopayments-kotlin/commit/111f8042de3d43d3d21d888ee0ee94e320a631a7))
* **api:** payment service periods, retry attempts and subscription renewal payment_id ([fe59b28](https://github.com/dodopayments/dodopayments-kotlin/commit/fe59b2810548462fd554d00b14a4e6d784288b83))

## [1.120.4](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.120.3...v1.120.4) (2026-10-09)


### Bug Fixes

* **kotlin:** type payment webhook disputes as the Dispute model ([2db5ad9](https://github.com/dodopayments/dodopayments-kotlin/commit/2db5ad9e17f281d7ab20e13bbc13adb979cab4e5))
* **kotlin:** type payment webhook disputes as the Dispute model ([77e679c](https://github.com/dodopayments/dodopayments-kotlin/commit/77e679c43777696b46ddfc0ef94bc2f0ed879b3a))

## [1.120.3](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.120.2...v1.120.3) (2026-10-09)


### Bug Fixes

* **kotlin:** sign Maven Central publications with the Gradle-property signing key ([806716c](https://github.com/dodopayments/dodopayments-kotlin/commit/806716cfb47178e438de0148b02b836b9f8d06c1))
* **kotlin:** sign Maven Central publications with the Gradle-property signing key ([8f8fce5](https://github.com/dodopayments/dodopayments-kotlin/commit/8f8fce5df02368b46eaf840ef1f15c1324404c95))

## [1.120.2](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.120.1...v1.120.2) (2026-10-09)


### Bug Fixes

* **deps:** upgrade SDK toolchains (pnpm, uv, TypeScript 7, Gradle 9, okhttp 5, zod 4) and stop cursor pagination on done ([c93665a](https://github.com/dodopayments/dodopayments-kotlin/commit/c93665ac5fbd236400956718eacc559e523e0611))
* **deps:** upgrade SDK toolchains (pnpm, uv, TypeScript 7, Gradle 9, okhttp 5, zod 4) and stop cursor pagination on done ([9be257e](https://github.com/dodopayments/dodopayments-kotlin/commit/9be257ee28283aefe7017dcf2976eda9b4527d96))

## [1.120.1](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.120.0...v1.120.1) (2026-10-09)


### Bug Fixes

* **deps:** refresh generated SDK dependencies and CI action pins ([c4a3562](https://github.com/dodopayments/dodopayments-kotlin/commit/c4a35625b2687b1bc93fdde1e9e069c9ac583388))
* **deps:** refresh generated SDK dependencies and CI action pins ([af99fcc](https://github.com/dodopayments/dodopayments-kotlin/commit/af99fcc50603f5be212c64ebf82ca7f75c70aa9e))

## [1.120.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.119.0...v1.120.0) (2026-10-06)


### Features

* **api:** change-plan cancel_older_payment_link and return_url ([c7b42f1](https://github.com/dodopayments/dodopayments-kotlin/commit/c7b42f187513a985346331aca14674f8902bd8ee))
* **api:** change-plan cancel_older_payment_link and return_url ([8c31a1f](https://github.com/dodopayments/dodopayments-kotlin/commit/8c31a1fd0b5ea0a3f8b4d13bfac36c2cf0418474))

## [1.119.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.118.0...v1.119.0) (2026-10-05)


### Features

* **api:** refund network references and subscription cancelled_by ([7b60796](https://github.com/dodopayments/dodopayments-kotlin/commit/7b607963863c022e1d181cd4b6f889344dd0985a))
* **api:** refund network references and subscription cancelled_by ([aff816e](https://github.com/dodopayments/dodopayments-kotlin/commit/aff816ed2bfa2f84d78611b980785b99a6436cb1))

## [1.118.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.117.0...v1.118.0) (2026-09-25)


### Features

* **api:** add moderation API and multi-subscription payments ([94b787f](https://github.com/dodopayments/dodopayments-kotlin/commit/94b787ffee65a0d5bd2f832d25a1ee33c14b52b7))
* **api:** add moderation API and multi-subscription payments ([4e1f207](https://github.com/dodopayments/dodopayments-kotlin/commit/4e1f207b1cb46ce9e382804665764e0866d73ed4))

## [1.117.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.116.0...v1.117.0) (2026-09-18)


### Features

* **api:** tax id checkout flag, ledger event types, email policy fields ([2f0bcd4](https://github.com/dodopayments/dodopayments-kotlin/commit/2f0bcd4c48a84164a56915b6e86b01345e7ae59c))
* **api:** tax id checkout flag, ledger event types, email policy fields ([690e647](https://github.com/dodopayments/dodopayments-kotlin/commit/690e647a64d1e865a4372c3c243704f4ca9f9ab7))


### Chores

* add Dependabot config for GitHub Actions ([637b58a](https://github.com/dodopayments/dodopayments-kotlin/commit/637b58ad00e0e80a07c15d393d8ad2c051d59f1a))

## [1.116.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.115.0...v1.116.0) (2026-09-10)


### Features

* **api:** add customer email logs ([f5018d4](https://github.com/dodopayments/dodopayments-kotlin/commit/f5018d4177814eef1bf9114469d1bb20a808d37a))
* **api:** add customer email logs ([3d612e7](https://github.com/dodopayments/dodopayments-kotlin/commit/3d612e759d7758038b3cd91df41ee91f72146739))

## [1.115.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.114.0...v1.115.0) (2026-09-01)


### Features

* **api:** add customer blocklist and manual payment retry ([c2d7977](https://github.com/dodopayments/dodopayments-kotlin/commit/c2d7977eace0ff0b269a1c1abccdf4cd5f790da9))
* **api:** add customer blocklist and manual payment retry ([c3c4f49](https://github.com/dodopayments/dodopayments-kotlin/commit/c3c4f49f7f9c591e3b2ad05d350d1a7bb4d0260b))

## [1.114.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.113.0...v1.114.0) (2026-08-24)


### Features

* **api:** return checkout handles from subscription change-plan ([f2640b8](https://github.com/dodopayments/dodopayments-kotlin/commit/f2640b8ecc727e4181e5c8aba5c15bab203704b9))
* **api:** return checkout handles from subscription change-plan ([63b7441](https://github.com/dodopayments/dodopayments-kotlin/commit/63b744119556fb3233bbbef59efc62b94bd4c82d))

## [1.113.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.112.0...v1.113.0) (2026-08-17)


### Features

* **api:** add brand archive endpoint ([adf0156](https://github.com/dodopayments/dodopayments-kotlin/commit/adf015639546e70c7d7ce10e3a2d4dfe8181cbbe))
* **api:** add brand archive endpoint ([8defad4](https://github.com/dodopayments/dodopayments-kotlin/commit/8defad4834557a7f4cc3a8d8d1bcf984cc55d1d1))

## [1.112.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.111.0...v1.112.0) (2026-08-13)


### Features

* **api:** add subscription pause/unpause ([1c04edd](https://github.com/dodopayments/dodopayments-kotlin/commit/1c04edddfbce7c107928807b0f8ad4c5a2d07be3))
* **api:** add subscription pause/unpause ([041ea55](https://github.com/dodopayments/dodopayments-kotlin/commit/041ea55cddc0c0b81488f95a82de6496999ddf88))

## [1.111.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.110.0...v1.111.0) (2026-08-05)


### Features

* **api:** add addon single_quantity_price and live_tutoring tax category ([7fb2f79](https://github.com/dodopayments/dodopayments-kotlin/commit/7fb2f79a0227af5a2e3f3d9cd79ad98075f60912))
* **api:** add addon single_quantity_price and live_tutoring tax category ([6a58b63](https://github.com/dodopayments/dodopayments-kotlin/commit/6a58b63844d2397c389c5b4f35eeb3519cb68036))

## [1.110.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.109.0...v1.110.0) (2026-07-31)


### Features

* **api:** add payout webhook events and remove payment failure_details ([ac16d96](https://github.com/dodopayments/dodopayments-kotlin/commit/ac16d960b8b24eb1f4ffd186c0bdd0122037cd57))
* **api:** add payout webhook events and remove payment failure_details ([019f876](https://github.com/dodopayments/dodopayments-kotlin/commit/019f876d4385f48fae1dce83c7a0abb810e0f733))

## [1.109.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.108.1...v1.109.0) (2026-07-24)


### Features

* **api:** add discount customers endpoints, trial support, currency options, and failure details ([9b2017d](https://github.com/dodopayments/dodopayments-kotlin/commit/9b2017d65cd096e38671060792b4b872f105ddd6))
* **api:** add discount customers endpoints, trial support, currency options, and failure details ([c96b2e7](https://github.com/dodopayments/dodopayments-kotlin/commit/c96b2e77eb1ca00fb3f9d4ec0cfaf2055d1c4d23))
* **api:** add discount customers endpoints, trial support, currency options, and failure details ([04757b9](https://github.com/dodopayments/dodopayments-kotlin/commit/04757b9ed49099b74223939db41e49f97b841631))

## [1.108.1](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.108.0...v1.108.1) (2026-07-09)


### Bug Fixes

* **api:** add subscription.update_payment_method webhook and payment-method fields ([548b503](https://github.com/dodopayments/dodopayments-kotlin/commit/548b503ff14f56337f1a7c858fb429de18f53847))
* **api:** add subscription.update_payment_method webhook and payment-method fields ([35f4968](https://github.com/dodopayments/dodopayments-kotlin/commit/35f49685c6127b1a34cf3d92c68ae37957911b6d))

## [1.108.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.107.0...v1.108.0) (2026-07-06)


### Features

* **api:** add subscription period override fields to subscription update ([36e06cb](https://github.com/dodopayments/dodopayments-kotlin/commit/36e06cb18e2bfb1a827b60622232d80329633130))
* **api:** add subscription period override fields to subscription update ([ee2b295](https://github.com/dodopayments/dodopayments-kotlin/commit/ee2b2959eb53946cd9ac4ce8c47ed23821e846d0))

## [1.107.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.106.1...v1.107.0) (2026-07-04)


### Features

* **api:** register Feature/FeatureType models and expose customer entitlement-grants list endpoint ([56a28e2](https://github.com/dodopayments/dodopayments-kotlin/commit/56a28e2254a67e91551d040d23dafe8be0f31af2))
* **api:** register Feature/FeatureType models and expose customer entitlement-grants list endpoint ([c8fbdda](https://github.com/dodopayments/dodopayments-kotlin/commit/c8fbddac3d47c3b162ae97886a181aecef2ecffb))

## [1.106.1](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.106.0...v1.106.1) (2026-06-27)


### Bug Fixes

* **api:** add allow_editing_addons checkout flag and refine schema descriptions ([5441eec](https://github.com/dodopayments/dodopayments-kotlin/commit/5441eecd534d4e7cb3abf7039f6b5e5176698ccb))
* **api:** add allow_editing_addons checkout flag and refine schema descriptions ([4ffc351](https://github.com/dodopayments/dodopayments-kotlin/commit/4ffc351f15a83168f7656ee0c09d942d7c478464))

## [1.106.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.105.1...v1.106.0) (2026-06-23)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([1a4918d](https://github.com/dodopayments/dodopayments-kotlin/commit/1a4918d2190ddeb1b263f3af0add5af3f52af8fb))
* **api:** regenerate SDK from latest OpenAPI spec ([22a36de](https://github.com/dodopayments/dodopayments-kotlin/commit/22a36de46136dca63557b472d9cbefbaa0ffcd90))

## [1.105.1](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.105.0...v1.105.1) (2026-06-17)


### Chores

* restore release-please-owned files from main ([15f5ded](https://github.com/dodopayments/dodopayments-kotlin/commit/15f5ded7471dd9dbf4c49c61f817a1e7737a3f2a))

## [1.105.0](https://github.com/dodopayments/dodopayments-kotlin/compare/v1.104.0...v1.105.0) (2026-06-16)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([79351a6](https://github.com/dodopayments/dodopayments-kotlin/commit/79351a65eda18aab4d5c569251a3f14198b0f545))
