import com.android.build.api.dsl.androidLibrary
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

group = "io.github.thelacspace"
val lucideVersion = libs.versions.lucide.get()
val libraryPostfix = "-1"
version = "$lucideVersion$libraryPostfix"

val generateLucide by tasks.registering {
    group = "generation"
    description = "Generates Lucide icons from SVG files"
    dependsOn(":generator:generate")
}

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.vanniktech.mavenPublish)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.klibsIoNotifier)
}

kotlin {
    jvm()
    androidLibrary {
        namespace = "io.github.thelacspace.lucide.compose"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()

        withJava() // enable java compilation support
        withHostTestBuilder {}.configure {}
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }

        compilerOptions {
            jvmTarget.set(
                JvmTarget.JVM_11
            )
        }
    }
    iosX64()
    iosArm64()
    iosSimulatorArm64()
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.ui)
        }
        jvmMain.dependencies {

        }
        jvmTest.dependencies {
            implementation(kotlin("test"))
            implementation(compose.desktop.currentOs)
        }
    }
}

tasks.named<Test>("jvmTest") {
    // Lets IconRenderingTest compare the generated icons with Lucide's SVG files.
    providers.gradleProperty("lucideIconsDir").orNull?.let {
        val iconsDir = rootProject.file(it)
        inputs.dir(iconsDir)
        systemProperty("lucideIconsDir", iconsDir.absolutePath)
    }
    testLogging.showStandardStreams = true
}

mavenPublishing {
    publishToMavenCentral()

    signAllPublications()

    coordinates(group.toString(), "lucide-compose", version.toString())

    pom {
        name = "Lucide Compose"
        description = "Lucide Icons for Compose (Android/Multiplatform)"
        inceptionYear = "2026"
        url = "https://github.com/thelacspace/lucide-compose"
        licenses {
            license {
                name = "The Apache License, Version 2.0"
                url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                distribution = "https://www.apache.org/licenses/LICENSE-2.0.txt"
            }
        }
        developers {
            developer {
                id = "thelacspace"
                name = "The Lac's Space"
                email = "dpplinh28@gmail.com"
                url = "https://github.com/thelacspace"
            }
        }
        scm {
            url = "https://github.com/thelacspace/lucide-compose"
            connection = "scm:git:git://github.com/thelacspace/lucide-compose.git"
            developerConnection = "scm:git:ssh://github.com/thelacspace/lucide-compose.git"
        }
    }
}

