import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.1.21"
    id("io.ktor.plugin") version "3.3.1"
    id("org.jetbrains.kotlin.plugin.serialization") version "2.0.21"
    application
}

group = "dev.lukas"
version = "0.0.1"

application {
    mainClass.set("io.ktor.server.netty.EngineMain")
}

repositories {
    mavenCentral()
}

val ktorVersion: String by project
val kotlinVersion: String by project
val logbackVersion: String by project

dependencies {
    // Manage Ktor versions via BOM
    implementation(platform("io.ktor:ktor-bom:$ktorVersion"))

    // Core + engine
    implementation("io.ktor:ktor-server-core")
    implementation("io.ktor:ktor-server-netty")

    // Core plugins
    implementation("io.ktor:ktor-server-content-negotiation")
    implementation("io.ktor:ktor-serialization-kotlinx-json")
    implementation("io.ktor:ktor-server-call-logging")
    implementation("io.ktor:ktor-server-compression")
    implementation("io.ktor:ktor-server-status-pages")
    implementation("io.ktor:ktor-server-resources")
    implementation("io.ktor:ktor-server-config-yaml")

    // Extra features
    implementation("io.ktor:ktor-server-host-common")
    implementation("io.ktor:ktor-server-sse")     // live updates
    implementation("io.ktor:ktor-server-csrf")    // optional security
    implementation("io.ktor:ktor-server-di")      // optional DI

    // Logging
    implementation("ch.qos.logback:logback-classic:$logbackVersion")

    // Testing
    testImplementation("io.ktor:ktor-server-test-host")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:$kotlinVersion")
}

/**
 * Modern Kotlin 2.0+ compilerOptions DSL
 * Replaces the old kotlinOptions block
 */
kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
        freeCompilerArgs.addAll(
            "-Xjsr305=strict",
            "-Xcontext-receivers"
        )
    }
}

ktor {
    fatJar {
        archiveFileName.set("ktor-app.jar")
    }
}