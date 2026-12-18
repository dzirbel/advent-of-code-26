plugins {
    kotlin("jvm") version "2.5.0"
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.9.3")

    testImplementation(kotlin("test"))
}

private fun registerRun(name: String, entryPoint: String) = tasks.register<JavaExec>(name) {
    group = "application"
    description = "Run ${name.removePrefix("run").let { if (it.isEmpty() || it == "All") "all days" else it }}"
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("com.dominiczirbel.$entryPoint")
    javaLauncher.set(javaToolchains.launcherFor(java.toolchain))
}

registerRun("run", "MainKt")
registerRun("runAll", "MainKt")

val dayPattern = Regex("""Day(\d+)[ab]\.kt""")
for (file in fileTree("src/main")) {
    val match = dayPattern.matchEntire(file.name) ?: continue
    val name = file.nameWithoutExtension
    registerRun("run$name", "day${match.groupValues[1]}.${name}Kt")
}
