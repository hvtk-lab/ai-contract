@file:OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    jvmToolchain(21)
    jvm()
    wasmJs {
        browser()
    }

    sourceSets {
        commonMain.dependencies {
            api(projects.contract.common)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

val updateFixturesProvider = providers.gradleProperty("updateFixtures").orElse("false")
val fixturesDirProvider = rootProject.layout.projectDirectory.dir("fixtures")

tasks.withType<Test>().configureEach {
    systemProperty("updateFixtures", updateFixturesProvider.get())
    systemProperty("fixturesDir", fixturesDirProvider.asFile.absolutePath)
}
