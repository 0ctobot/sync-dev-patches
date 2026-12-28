extension {
    name = "extensions/syncdev.mpe"
}

android {
    namespace = "io.github.octobot.syncdev.extension"
}

dependencies {
    compileOnly(project(":extensions:syncdev:stubs"))
    compileOnly(libs.okhttp)
}

// The extension is plain Java. Keep the Kotlin standard library, which the Android plugin adds to every
// module, out of the code merged into Sync.
configurations.matching { it.name.endsWith("RuntimeClasspath") }.configureEach {
    exclude(group = "org.jetbrains.kotlin")
}
