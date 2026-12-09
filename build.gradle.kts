plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.binary.compatibility.validator)
}

val contractVersion: String = providers.gradleProperty("version").orNull
    ?.takeIf { it != "unspecified" }
    ?: "0.1.0-SNAPSHOT"

group = "io.github.hvtklab.heroai.contract"
version = contractVersion

subprojects {
    group = rootProject.group
    version = rootProject.version
}
