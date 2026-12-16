pluginManagement {
    repositories {
        mavenLocal()
        maven {
            name = "Maven Central Mirror | Google"
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
        gradlePluginPortal()
    }
}

rootProject.name = "transformers"