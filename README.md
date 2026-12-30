# Shared Kernel

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.x-purple.svg)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

The **Shared Kernel** is a core library used across the microservices ecosystem (e.g., `order-service`, 
`shipping-service`) to maintain consistency for shared domain concepts and to prevent code duplication and ensure
a "Ubiquitous Language" across bounded contexts, this library houses:

* **Value Objects:** like `Money`, `Address`, and `CustomerId`.
* **Domain Events:** Base classes or shared event definitions.

### Local Development

When developing features that affect multiple services, use `mavenLocal()` to test changes immediately without waiting
for a remote sync.

**To publish locally:**

```bash
./gradlew clean publishToMavenLocal
```

This installs the library as `io.github.rodwan-bakkar:shared-kernel:<version>`, where `<version>` is the one in
`build.gradle.kts`. That is a different name from the JitPack dependency services normally use (see
[Usage in Consumer Services](#usage-in-consumer-services)), so a service keeps using the pinned JitPack commit until you
replace that dependency. While testing a local change, use this in the service's `build.gradle.kts`:

```
repositories {
    mavenLocal()    // 1st Priority
    mavenCentral()  // 2nd Priority
    maven("https://jitpack.io")
}

dependencies {
    // Replaces com.github.ew-eugene:shared-kernel:<commit> while testing locally
    implementation("io.github.rodwan-bakkar:shared-kernel:<version>")
}
```

Gradle searches `mavenLocal()` first, so it takes the local copy even if the same version exists on the internet. Restore
the JitPack dependency before committing the service.

### Publishing to Maven Central

The library is published to Maven Central via github workflow using a
[gradle plugin](https://github.com/vanniktech/gradle-maven-publish-plugin) to achieve this task. You can check the
[documentation](https://vanniktech.github.io/gradle-maven-publish-plugin/central/) for detailed explanation on how to
publish to Maven Central.

### Publishing through JitPack

[JitPack](https://jitpack.io) builds this repository from GitHub the first time a consumer asks for a commit, so there is
nothing to upload and no tag or release to create. `jitpack.yml` selects JDK 21 for that build. The build log of a commit
is at `https://jitpack.io/com/github/ew-eugene/shared-kernel/<commit>/build.log`.

### Versioning Policy

Follow Semantic Versioning ([SemVer](https://semver.org/)):

- **MAJOR**: Breaking changes (e.g., package renaming).
- **MINOR**: New features/Value Objects (Backward compatible).
- **PATCH**: Bug fixes or internal optimizations.

**SNAPSHOTS**: Use the `-SNAPSHOT` suffix (e.g., `0.1.1-SNAPSHOT`) during development to allow overwriting the local
JAR in `mavenLocal()` without constantly incrementing the version. This is helpful because Maven Central and local
release repositories do not allow overwriting or "re-publishing" the same version number once it has been released;
snapshots are the only mutable version type in the Maven ecosystem.

### Usage in Consumer Services

Consumer services uses this dependency by adding the following to `build.gradle.kts`:

```
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.ew-eugene:shared-kernel:<commit>")
}
```

Replace `<commit>` with the full hash of a commit on `main`. Always pin an exact commit, never a branch such as
`main-SNAPSHOT`, so that a build cannot change without a change in the consumer. To upgrade, change the hash.
