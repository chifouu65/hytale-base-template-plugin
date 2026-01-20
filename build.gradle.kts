plugins {
    id("java")
}

group = "fr.noahlh"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    compileOnly(files("libs/HytaleServer.jar"))
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

val hytaleServerDirPath = (findProperty("hytale.serverDir") as String?)
    ?: "C:/Users/User/AppData/Roaming/Hytale/install/release/package/game/latest/Server"
val hytaleModsDirPath = (findProperty("hytale.modsDir") as String?)
    ?: "$hytaleServerDirPath/mods"

val hytaleServerDir = file(hytaleServerDirPath)
val hytaleModsDir = file(hytaleModsDirPath)

val cleanOldModJar by tasks.registering(Delete::class) {
    delete(fileTree(hytaleModsDir) { include("*.jar") })
}

val copyBuildToMods by tasks.registering(Copy::class) {
    dependsOn(tasks.jar, cleanOldModJar)
    from(tasks.jar.flatMap { it.archiveFile })
    into(hytaleModsDir)
}

val runHytaleServer by tasks.registering(Exec::class) {
    dependsOn(copyBuildToMods)
    workingDir = hytaleServerDir
    commandLine("java", "-jar", "HytaleServer.jar", "--assets", "..\\Assets.zip")
    standardOutput = System.out
    errorOutput = System.err
}

tasks.named("build") {
    finalizedBy(copyBuildToMods, runHytaleServer)
}