plugins {
    id("dodo-payments.kotlin")
    application
}

dependencies {
    implementation(project(":dodo-payments-kotlin-core"))
    implementation(project(":dodo-payments-kotlin-client-okhttp"))
}

// Each Kotlin sample of the README must compile. An error has the line number of the README.
val readmeSamples = tasks.register("readmeSamples") {
    val readme = rootProject.file("README.md")
    val directory = layout.buildDirectory.dir("readme")
    inputs.file(readme)
    outputs.dir(directory)
    doLast {
        val lines = readme.readLines()
        val packages = lines.mapNotNull { Regex("import ([\\w.]+\\.)(\\w+)").matchEntire(it)?.destructured }
            .associate { (packageName, type) -> type to packageName }
        // A sample can use these names, the variables of the first sample, and those of the samples before it in
        // its section.
        var shared = mapOf(
            "path" to "String",
            "yourHostnameVerifier" to "javax.net.ssl.HostnameVerifier",
            "yourProxy" to "java.net.Proxy",
            "yourSSLSocketFactory" to "javax.net.ssl.SSLSocketFactory",
            "yourTrustManager" to "javax.net.ssl.X509TrustManager",
        )
        var variables = shared
        directory.get().asFile.deleteRecursively()
        directory.get().asFile.mkdirs()
        lines.forEachIndexed { fence, line ->
            if (line.startsWith("## ")) variables = shared
            // The sample of the installation is for a build script.
            if (line != "```kotlin" || lines[fence + 1] == "repositories {") return@forEachIndexed

            val sample = lines.drop(fence + 1).takeWhile { it != "```" }
            val imports = sample.indexOfLast { it.startsWith("import ") } + 1
            val className = "ReadmeLine${fence + 2}"
            val fields = variables.map { (variable, type) -> "val $variable: $type get() = TODO();" }.joinToString(" ")
            val source = List(fence + 1) { "" } + sample.take(imports) +
                "class $className { class MyClass; $fields suspend fun sample() { ${sample[imports]}" +
                sample.drop(imports + 1) + "}}"
            directory.get().file("$className.kt").asFile.writeText(source.joinToString("\n"))

            variables += sample
                .mapNotNull { Regex("va[lr] (\\w+): ([A-Z][\\w<>, ]*) = .*").matchEntire(it)?.destructured }
                .associate { (variable, type) ->
                    variable to Regex("\\w+").replace(type) { packages[it.value].orEmpty() + it.value }
                }
            if ("client" !in shared) shared = variables
        }
    }
}
val readmeSourceSet = sourceSets.create("readme")
kotlin.sourceSets.named("readme") { kotlin.srcDir(readmeSamples) }
configurations[readmeSourceSet.implementationConfigurationName]
    .extendsFrom(configurations.implementation.get())
tasks.check { dependsOn(readmeSourceSet.classesTaskName) }

application {
    // Use `./gradlew :dodo-payments-kotlin-example:run` to run `Main`
    // Use `./gradlew :dodo-payments-kotlin-example:run -Pexample=Something` to run `SomethingExample`
    mainClass = "com.dodopayments.api.example.${
        if (project.hasProperty("example"))
            "${project.property("example")}ExampleKt"
        else
            "MainKt"
    }"
}
