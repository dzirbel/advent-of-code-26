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

// Each Day<number><a|b>.kt file is an entry point, with its package matching its source path.
val sourceDir = file("src/main/kotlin")
val dayPattern = Regex("""Day(\d+)[ab]""")
val runTasks = fileTree(sourceDir) { include("**/Day*.kt") }
    .filter { dayPattern.matches(it.nameWithoutExtension) }
    .sortedWith(
        compareBy<File> { dayPattern.matchEntire(it.nameWithoutExtension)!!.groupValues[1].toInt() }
            .thenBy { it.nameWithoutExtension.last() }
    )
    .map { file ->
        tasks.register<JavaExec>("run${file.nameWithoutExtension}") {
            group = "application"
            description = "Run ${file.nameWithoutExtension}."
            classpath = sourceSets.main.get().runtimeClasspath
            mainClass.set(
                file.relativeTo(sourceDir).invariantSeparatorsPath.removeSuffix(".kt").replace('/', '.') + "Kt"
            )
            javaLauncher.set(javaToolchains.launcherFor(java.toolchain))
        }
    }

// Run days sequentially, ordered by day number and then part.
runTasks.zipWithNext { previous, next -> next.configure { mustRunAfter(previous) } }

tasks.register("runAll") {
    group = "application"
    description = "Run all days in order."

    dependsOn(runTasks)
}
