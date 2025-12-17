plugins {
    kotlin("jvm") version "2.3.0"
}

group = "com.convexbase"
version = "1.0.2"

tasks.register<Copy>("copyDependencies") {
    from(configurations["compileClasspath"])
    into("build/libs")
}

repositories {
    mavenCentral()
}

dependencies {

    //libs.versions.toml dependencies
    implementation(libs.bundles.slf4j)
    implementation(libs.coroutines)
    testImplementation(libs.junit)

    // Align versions of all Kotlin components
    implementation(platform("org.jetbrains.kotlin:kotlin-bom"))
    implementation("org.jetbrains.kotlin:kotlin-stdlib")

    // Use the Kotlin test library.
    testImplementation("org.jetbrains.kotlin:kotlin-test")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
