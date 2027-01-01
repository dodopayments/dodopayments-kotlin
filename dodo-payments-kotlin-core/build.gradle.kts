plugins {
    id("dodo-payments.kotlin")
    id("dodo-payments.publish")
}

configurations.all {
    // `-PpublishedJackson` runs the tests on the version that we publish.
    if (name == "testRuntimeClasspath" && project.hasProperty("publishedJackson")) return@all

    resolutionStrategy {
        // Compile and test against a lower Jackson version to ensure we're compatible with it. Note that
        // we generally support 2.13.4, but test against 2.14.0 because 2.13.4 has some annoying (but
        // niche) bugs (users should upgrade if they encounter them). We publish with a higher version
        // (see below) to ensure users depend on a secure version by default.
        force("com.fasterxml.jackson.core:jackson-core:2.14.0")
        force("com.fasterxml.jackson.core:jackson-databind:2.14.0")
        force("com.fasterxml.jackson.core:jackson-annotations:2.14.0")
        force("com.fasterxml.jackson.datatype:jackson-datatype-jdk8:2.14.0")
        force("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.14.0")
        force("com.fasterxml.jackson.module:jackson-module-kotlin:2.14.0")
    }
}

dependencies {
    api("com.fasterxml.jackson.core:jackson-core:2.23.1")
    api("com.fasterxml.jackson.core:jackson-databind:2.23.1")
    api("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    api("com.google.errorprone:error_prone_annotations:2.54.0")
    api("com.standardwebhooks:standardwebhooks:1.3.0")

    implementation("com.fasterxml.jackson.core:jackson-annotations:2.23")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jdk8:2.23.1")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.23.1")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.23.1")

    testImplementation(kotlin("test"))
    testImplementation(project(":dodo-payments-kotlin-client-okhttp"))
    testImplementation("org.wiremock:wiremock-standalone:3.13.3")
    testImplementation("org.assertj:assertj-core:3.27.7")
    testImplementation("org.junit.jupiter:junit-jupiter-api:6.1.3")
    testImplementation("org.junit.jupiter:junit-jupiter-params:6.1.3")
    testImplementation("org.junit-pioneer:junit-pioneer:2.3.0")
    testImplementation("org.mockito:mockito-core:5.25.0")
    testImplementation("org.mockito:mockito-junit-jupiter:5.25.0")
    testImplementation("org.mockito.kotlin:mockito-kotlin:6.4.0")

    // Bind SLF4J to a no-op implementation in tests so the "No SLF4J providers
    // were found" warning isn't emitted to System.err on
    // first SLF4J use (e.g. via kotlinx-coroutines). LoggingHttpClientTest
    // captures System.err and would otherwise fail when the warning leaks in.
    testRuntimeOnly("org.slf4j:slf4j-nop:2.0.20")
}
