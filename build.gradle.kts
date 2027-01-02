plugins {
    id("org.jetbrains.dokka") version "2.3.1"
}

repositories {
    mavenCentral()
}

allprojects {
    group = "com.dodopayments.api"
    version = "1.134.3" // x-release-please-version
}

subprojects {
    // These are populated with dependencies by `buildSrc` scripts.
    tasks.register("format") {
        group = "Verification"
        description = "Formats all source files."
    }
    tasks.register("lint") {
        group = "Verification"
        description = "Verifies all source files are formatted."
    }
}

subprojects {
    apply(plugin = "org.jetbrains.dokka")
}
