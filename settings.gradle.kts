pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // Tesseract4Android (the owner's fork) is published only on JitPack; nothing else may resolve from it.
        maven("https://jitpack.io") {
            content { includeGroup("com.github.haziaferi.Tesseract4Android") }
        }
        // SPEC:R118 Robolectric's 239 MB framework jar comes only from Google's copy of Maven Central: Maven Central answered CI
        // runners 429 for it, three attempts in a row (#91), and the mirror did not.
        exclusiveContent {
            forRepository { maven("https://maven-central.storage-download.googleapis.com/maven2/") }
            filter { includeModule("org.robolectric", "android-all-instrumented") }
        }
    }
}

rootProject.name = "ScanKnifePlus"
include(":app")
include(":scanner-core")
