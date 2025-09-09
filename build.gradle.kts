import java.util.*
import java.util.Base64

plugins {
    kotlin("jvm") version "1.9.0"
    `maven-publish`
    signing
    id("co.uzzu.dotenv.gradle") version "4.0.0"
}

// Dotenv plugin automatically loads .env file


group = "io.github.mrtalhadev.testlib"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.sonatype.central:central-publishing-maven-plugin:0.8.0")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(8)
}

// Publishing configuration relies on environment variables from .env file

java {
    withJavadocJar()
    withSourcesJar()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = project.group.toString()
            artifactId = project.name
            version = project.version.toString()
            
            from(components["java"])
            
            pom {
                name.set("TestLib")
                description.set("A Kotlin library for testing purposes")
                url.set("https://github.com/mrtalhadev/TestLib")
                
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                
                developers {
                    developer {
                        id.set("mrtalhadev")
                        name.set("Talha")
                        email.set("creativejohnkdev@gmail.com")
                    }
                }
                
                scm {
                    connection.set("scm:git:git://github.com/mrtalhadev/TestLib.git")
                    developerConnection.set("scm:git:ssh://github.com/mrtalhadev/TestLib.git")
                    url.set("https://github.com/mrtalhadev/TestLib")
                }
            }
        }
    }
    
    repositories {
        maven {
            name = "sonatype"
            val releasesRepoUrl = "https://s01.oss.sonatype.org/service/local/staging/deploy/maven2/"
            val snapshotsRepoUrl = "https://s01.oss.sonatype.org/content/repositories/snapshots/"
            url = uri(if (version.toString().endsWith("SNAPSHOT")) snapshotsRepoUrl else releasesRepoUrl)
            
            credentials {
                username = if (project.hasProperty("env")) env.fetch("SONATYPE_USERNAME") else System.getenv("SONATYPE_USERNAME")
                password = if (project.hasProperty("env")) env.fetch("SONATYPE_PASSWORD") else System.getenv("SONATYPE_PASSWORD")
            }
        }
    }
}

signing {
    val signingKey = if (project.hasProperty("env")) env.fetch("GPG_PRIVATE_KEY") else System.getenv("GPG_PRIVATE_KEY")
    val signingKeyPassword = if (project.hasProperty("env")) env.fetch("SIGNING_PASSWORD") else System.getenv("SIGNING_PASSWORD")
    
    if (signingKey != null && signingKeyPassword != null) {
        useInMemoryPgpKeys(String(Base64.getDecoder().decode(signingKey)), signingKeyPassword)
        sign(publishing.publications["maven"])
    }
}

