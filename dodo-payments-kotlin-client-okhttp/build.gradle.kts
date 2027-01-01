plugins {
    id("dodo-payments.kotlin")
    id("dodo-payments.publish")
}

dependencies {
    api(project(":dodo-payments-kotlin-core"))
    api("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")

    implementation("com.squareup.okhttp3:okhttp:5.5.1")

    testImplementation(kotlin("test"))
    testImplementation("org.assertj:assertj-core:3.27.7")
}
