plugins {
    kotlin("jvm") version "2.0.21"
    id("me.champeau.jmh") version "0.7.2"
}

group = "ru.spbu.practice"
version = "0.1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")

    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

jmh {
    jmhVersion = "1.37"

    includeTests = false

    benchmarkMode = listOf("avgt")
    timeUnit = "us"
    iterations = 5
    warmupIterations = 5
    timeOnIteration = "1s"
    warmup = "1s"
    fork = 3
    warmupForks = 1
    threads = 1
    resultFormat = "JSON"
}
