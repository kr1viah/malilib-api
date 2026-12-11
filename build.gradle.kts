plugins {
    id("maven-publish")
    id("me.modmuss50.mod-publish-plugin")
    id("dev.kikugie.loom-back-compat")
}

fun prop(name: String): String = property(name) as String

fun requireEnv(name: String): String =
    providers.environmentVariable(name).orNull?.takeIf { it.isNotEmpty() }
        ?: throw GradleException("Missing $name")

val releaseGithub = rootProject.extra["releaseGithub"] as Boolean
val releaseModrinth = rootProject.extra["releaseModrinth"] as Boolean
val releaseMaven = rootProject.extra["releaseMaven"] as Boolean
val releaseCurseForge =  rootProject.extra["releaseCurseForge"] as Boolean
val releaseChangelog = rootProject.extra["releaseChangelog"] as String

val requiredJava: JavaVersion = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    sc.current.parsed >= "1.18" -> JavaVersion.VERSION_17
    sc.current.parsed >= "1.17" -> JavaVersion.VERSION_16
    else -> JavaVersion.VERSION_1_8
}

val testmod = sourceSets.create("testmod") {
    compileClasspath += sourceSets.main.get().output + sourceSets.main.get().compileClasspath
    runtimeClasspath += sourceSets.main.get().output + sourceSets.main.get().runtimeClasspath
}

version = "${property("mod_version")}+${sc.current.version}"
base.archivesName = "malilib-api"

repositories {
    fun maven(group: String, vararg sources: Pair<String, String>) {
        val repos = sources.map { (theName, url) ->
            maven(url) {
                name = theName
            }
        }

        exclusiveContent {
            forRepositories(*repos.toTypedArray())
            filter {
                includeGroup(group)
            }
        }
    }

//    // this evil declaration lets gradle search for both in .../maven/sakura-ryoko and .../maven/ for dependencies
//    exclusiveContent {
//        forRepository {
//            ivy("https://masa.dy.fi/maven/") {
//                name = "masa"
//
//                patternLayout {
//                    setM2compatible(true)
//                    artifact(GRADLE_ARTIFACT_PATTERN)
//                    artifact("sakura-ryoko/${GRADLE_ARTIFACT_PATTERN}")
//                }
//
//                metadataSources {
//                    artifact()
//                }
//            }
//        }
//
//        filter {
//            includeGroup("fi.dy.masa.malilib")
//        }
//    }

    maven("fi.dy.masa.malilib", "masa" to "https://masa.dy.fi/maven/", "sakura-ryoko" to "https://masa.dy.fi/maven/sakura-ryoko")
    maven("net.kr1v", "kr1v" to "https://repo.repsy.io/kr1v/maven/")
    maven("maven.modrinth", "Modrinth" to "https://api.modrinth.com/maven")
    mavenLocal()
    mavenCentral()
}

dependencies {
    fun DependencyHandler.modNotTransitive(dependencyNotation: String, dependencyConfiguration: Action<ExternalModuleDependency>): ExternalModuleDependency {
        modLocalRuntime(dependencyNotation, dependencyConfiguration)
        return modCompileOnly(dependencyNotation, dependencyConfiguration)
    }

    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    loomx.applyMojangMappings()
    modImplementation("net.fabricmc:fabric-loader:${property("loader_version")}")

    modNotTransitive("fi.dy.masa.malilib:malilib-fabric-${property("malilib")}") {
        exclude(group = "io.github.prospector")
        exclude(group = "me.fallenbreath")
    }

    modCompileOnly("maven.modrinth:modmenu:${property("modmenu_version")}")

    include(implementation("net.kr1v:malilib-api-processor:1.0.0")!!)
    "testmodAnnotationProcessor"("net.kr1v:malilib-api-processor:1.0.0")
}

loom {
    fabricModJsonPath.set(rootProject.file("src/main/resources/fabric.mod.json"))
    runConfigs.configureEach {
        generateRunConfig.set(false)
//        runDir("../../run")
    }
    decompilerOptions.named("vineflower") {
        options.put("mark-corresponding-synthetics", "1")
    }
    runs {
        register("testmodClient") {
            client()
            displayName.set("Testmod Client")
            sourceSet.set(testmod.name)
        }
    }
    mods {
        register("malilib-api") {
            sourceSet(sourceSets.main.get())
        }
        register("malilib-api-test") {
            sourceSet(testmod)
        }
    }

    runConfigs.all {
        preferGradleTask = true
        generateRunConfig = true
        runDirectory = rootProject.file("run")
        jvmArguments.add("-Dmixin.debug.export=true")
    }
}

java {
    withSourcesJar()
    sourceCompatibility = requiredJava
    targetCompatibility = requiredJava
}

val versionRange: Pair<String, String> = when (sc.current.version) {
    "1.15.2"  -> "1.14"   to "1.15.2"
    "1.16.5"  -> "1.16"   to "1.16.5"
    "1.17.1"  -> "1.17"   to "1.17.1"
    "1.19.4"  -> "1.18"   to "1.19.4"
    "1.20.1"  -> "1.20"   to "1.20.1"
    "1.20.4"  -> "1.20.3" to "1.20.4"
    "1.21"    -> "1.21"   to "1.21.1"
    "1.21.5"  -> "1.21.2" to "1.21.5"
    "1.21.8"  -> "1.21.6" to "1.21.8"
    "1.21.10" -> "1.21.9" to "1.21.10"
    "26.1"    -> "26.1"   to "26.1.2"
    else -> sc.current.version to sc.current.version
}

tasks {
    processResources {
        val versions = ">=${versionRange.first} <=${versionRange.second}"
        val projectVersion = project.version.toString()
        val loaderVersion = prop("loader_version")

        inputs.property("versions", versions)
        inputs.property("version", projectVersion)
        inputs.property("minecraft_version", { project.property("minecraft_version") })
        inputs.property("loader_version", loaderVersion)
        filteringCharset = "UTF-8"

        filesMatching("fabric.mod.json") {
            expand(
                "version" to projectVersion,
                "minecraft_version" to "${project.property("minecraft_version")}",
                "loader_version" to loaderVersion,
                "versions" to versions,
            )
        }
        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        filesMatching("*.mixins.json") {
            expand("java" to mixinJava)
        }
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        description = "Builds mod jars and copies results to `build/libs/{mod version}/`"

        inputs.property("version", project.property("mod_version"))
        from(loomx.modJar.flatMap { it.archiveFile }, loomx.modSourcesJar.flatMap { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod_version")}"))
    }

    withType<JavaCompile>().configureEach {
        options.compilerArgs.addAll(listOf("-Xlint:-options", "-Xlint:-unchecked"))
    }
}

stonecutter {
    replacements.string(current.parsed >= "1.21.11") {
        replace(
            "net.minecraft.Util",
            "net.minecraft.util.Util"
        )
    }

    replacements.string(current.parsed >= "26.1") {
        replace(
            "GuiGraphics",
            "GuiGraphicsExtractor"
        )
    }
}

publishMods {
    file.set(loomx.modJar.get().archiveFile)
    modLoaders.add("fabric")

    if (releaseGithub) {
        github {
            accessToken = providers.environmentVariable("GITHUB_TOKEN")

            parent(project(":").tasks.named("publishGithub"))
        }
    }

    changelog = releaseChangelog

    if (releaseCurseForge) {
        curseforge {
            accessToken = providers.environmentVariable("CURSEFORGE_TOKEN")
            projectId = "1471872"
            type = STABLE

            minecraftVersionRange {
                start = versionRange.first
                end = versionRange.second
            }

            javaVersions.add(requiredJava)

            client = true
            server = false

            requires("malilib")

            changelogType = "markdown"
        }
    }

    if (releaseModrinth) {
        modrinth {
            accessToken = providers.environmentVariable("MODRINTH_TOKEN")
            projectId = "Qppvg0Y6"
            type = STABLE

            minecraftVersionRange {
                start = versionRange.first
                end = versionRange.second
            }

            environment.set(CLIENT_ONLY)

            requires("malilib")
        }
    }
}

publishing {
    publications {
        register<MavenPublication>("mavenJava") {
            groupId = "net.kr1v"
            artifactId = "${property("archives_base_name")}"
            version = "${property("mod_version")}-${property("minecraft_version")}"

            from(components["java"])
        }
    }
    repositories {
        if (releaseMaven) {
            mavenLocal()
            maven {
                name = "repsy"
                url = uri("https://repo.repsy.io/kr1v/maven/")
                credentials {
                    username = requireEnv("REPSY_USERNAME")
                    password = requireEnv("REPSY_TOKEN")
                }
            }
        }
    }
}