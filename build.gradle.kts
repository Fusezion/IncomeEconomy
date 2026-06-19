plugins {
	kotlin("jvm") version libs.versions.kotlin.get()
	alias(libs.plugins.shadow)
	alias(libs.plugins.run.paper)
}

repositories {
	mavenCentral()
	maven("https://repo.papermc.io/repository/maven-public/")
	maven("https://repo.nightexpressdev.com/releases")
}

dependencies {
	compileOnly(libs.paper.api)
	compileOnly(libs.excellenteconomy)
	compileOnly(libs.nightcore)
	implementation(libs.kotlin.stdlib)
}

kotlin {
	jvmToolchain(21)
}

java {
	withSourcesJar()
	withJavadocJar()
}

tasks {

	shadowJar {
		archiveClassifier.set("")
	}

	build {
		dependsOn(shadowJar)
	}

	runServer {
		minecraftVersion(libs.versions.minecraft.get())
		jvmArgs("-Xms2G", "-Xmx2G", "-Dcom.mojang.eula.agree=true")
	}

	processResources {
		val props = mapOf("version" to version, "description" to project.description)
		filesMatching("paper-plugin.yml") {
			expand(props)
		}
	}
}
