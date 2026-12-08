plugins {
    alias(novaLibs.plugins.kotlin)
    alias(novaLibs.plugins.nova)
}

group = "com.example.novashowcase"
version = "1.0.0"

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://repo.xenondevs.xyz/releases/")
    maven("https://repo.papermc.io/repository/maven-public/")
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        freeCompilerArgs.addAll(
            "-Xname-based-destructuring=complete"
        )
    }
}

dependencies {
    implementation(novaLibs.nova)
}

addon {
    name.set("NovaShowcase")
    version.set(project.version.toString())
    main.set("com.example.novashowcase.NovaShowcase")
    description.set("Complete Nova 2.0 flagship reference addon showcasing full Maple wood set (shelf, 16-angle signs, boats), crystals, plants, crops, emerald armor/tools/spear/hammer/paxel, void totem, resonating mace, stormseeker trident, ender bundle, custom jukebox disc, echo rod, and withered bone meal.")
    authors.set(listOf("NovaShowcase"))
}

tasks.named("assemble") {
    dependsOn("addonJar")
}
