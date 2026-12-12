rootProject.name = "contract-consumer"

dependencyResolutionManagement {
    repositories {
        exclusiveContent {
            forRepository { maven { url = uri("../build/verification/maven") } }
            filter { includeGroup("io.github.hvtklab.heroai.contract") }
        }
        mavenCentral()
    }
    versionCatalogs {
        create("libs") { from(files("../gradle/libs.versions.toml")) }
    }
}
