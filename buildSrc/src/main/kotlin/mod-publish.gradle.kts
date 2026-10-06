import me.modmuss50.mpp.PublishModTask
import org.gradle.util.internal.VersionNumber

plugins {
    id("me.modmuss50.mod-publish-plugin")
}

afterEvaluate {
    publishMods {
        val disableObfuscation = (findProperty("fabric.loom.disableObfuscation") ?: false).toString().toBoolean()
        val version = VersionNumber.parse(findProperty("minecraft.version").toString())
        file = tasks.named<AbstractArchiveTask>(if (disableObfuscation) "jar" else "remapJar").get().archiveFile.get()
        type = STABLE
        displayName = "NoExpensive ${project.version}"
        changelog = rootProject.file("changelog.md").readText(Charsets.UTF_8)
        // Modrinth only takes the fabric loader from 18w43b (1.14) on, so a version below it is published
        // as legacy fabric, the loader such a build is written against anyway.
        val modrinthPublishing = gradle.startParameter.taskNames.any {
            it.substringAfterLast(':').let { name -> name == "publishModrinth" || name == "publishMods" }
        }
        modLoaders.add(
            if (modrinthPublishing && version < VersionNumber.parse("1.14.4")) "legacy-fabric" else "fabric"
        )

        val modern = version >= VersionNumber.parse("1.14")

        curseforge {
            projectId = "387108"
            accessToken = providers.gradleProperty("curseforge.token")
            minecraftVersions.add(property("minecraft.version").toString())
            client = true
            server = true
            requires("fabric-language-kotlin", "mineconf", if (modern) "fabric-api" else "legacy-fabric-api")
        }

        modrinth {
            projectId = "2nz0kJ1N"
            accessToken = providers.gradleProperty("modrinth.token")
            minecraftVersions.add(property("minecraft.version").toString())
            requires("fabric-language-kotlin", "mineconf", if (modern) "fabric-api" else "legacy-fabric-api")
        }

        github {
            repository = "Enaium/fabric-mod-NoExpensive"
            accessToken = providers.gradleProperty("github.token")
            commitish = "master"
        }

        tasks.withType<PublishModTask>().configureEach {
            dependsOn(tasks.named(if (disableObfuscation) "jar" else "remapJar"))
        }
    }
}