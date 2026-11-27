pluginManagement {
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        4
        maven { url = uri("https://maven.aliyun.com/repository/releases") }
        5
        maven { url = uri("https://maven.aliyun.com/repository/central") }
        6
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        7
        maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin")}
        8
        maven { url = uri("https://maven.aliyun.com/repository/apache-snapshots") }
        9
        maven { url = uri("https://maven.aliyun.com/nexus/content/groups/public/")}
        10
        maven { url = uri("https://jitpack.io") }
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        4
        maven { url = uri("https://maven.aliyun.com/repository/releases") }
        5
        maven { url = uri("https://maven.aliyun.com/repository/central") }
        6
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        7
        maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin")}
        8
        maven { url = uri("https://maven.aliyun.com/nexus/content/groups/public/") }
        9
        maven { url = uri("https://jitpack.io") }
        google()
        mavenCentral()
    }
}

rootProject.name = "firstpractice"
include(":app")
