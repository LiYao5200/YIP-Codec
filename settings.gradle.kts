pluginManagement {
    repositories {
        maven {
            url = uri("https://maven.aliyun.com/repository/gradle-plugin")
        }
        maven {
            url = uri("https://maven.aliyun.com/repository/google")
        }
        maven {
            url = uri("https://maven.aliyun.com/repository/public")
        }
        maven {
            url = uri("https://maven.aliyun.com/repository/central")
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "YIP-Codec"

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}