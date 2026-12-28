// Tutor engine + pronunciation / speech core, shared by the Android app (JVM) and the web and PC versions (Kotlin/JS).
// The web build consumes the ES modules of `syncWeb`; see docs/WEB_PC_BUILD.md.
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    jvm {
        compilerOptions { jvmTarget.set(JvmTarget.JVM_11) }   // the app compiles for Java 11
    }
    js(IR) {
        nodejs()                                              // no browser() target: no webpack / karma
        binaries.library()
        useEsModules()
        generateTypeScriptDefinitions()
        compilerOptions { target.set("es2015") }
    }
    compilerOptions { freeCompilerArgs.add("-Xexpect-actual-classes") }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.coroutines.core)
        }
        jvmMain.dependencies {
            // The ai.onnxruntime API. compileOnly: the app ships onnxruntime-android, which has the same classes.
            compileOnly("com.microsoft.onnxruntime:onnxruntime:1.29.0")
        }
        jvmTest.dependencies {
            implementation(libs.junit)
            implementation("com.microsoft.onnxruntime:onnxruntime:1.29.0")
        }
    }
}

tasks.named<Test>("jvmTest") {
    // the models and the DB of the content pack
    systemProperty("lola.content", rootProject.file("obb/content").absolutePath)
    systemProperty("lola.parity", rootProject.file("web/tests/parity").absolutePath)
    maxHeapSize = "2g"
}

// Offline: use the installed Node.js, never download Node or Yarn.
plugins.withType<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsPlugin> {
    the<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsEnvSpec>().download.set(false)
}
rootProject.plugins.withType<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin> {
    rootProject.the<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootEnvSpec>().download.set(false)
}

// Copies the compiled ES modules (+ .d.ts) into the web workspace.
tasks.register<Sync>("syncWeb") {
    from(tasks.named("jsProductionLibraryCompileSync"))
    into(rootProject.file("web/packages/shared-kt/dist"))
}
