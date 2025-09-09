import java.util.*
import java.util.Base64


plugins {
    kotlin("jvm") version "1.9.20"
    `maven-publish`
    signing
    id("com.vanniktech.maven.publish") version "0.34.0"
    id("co.uzzu.dotenv.gradle") version "4.0.0"
}

// Dotenv plugin automatically loads .env file


group = "io.github.mrtalhadev.testlib"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(8)
}

// Publishing configuration relies on environment variables from .env file

// Javadoc and sources jars are handled automatically by the Vanniktech plugin

mavenPublishing {
    publishToMavenCentral()

    signAllPublications()
}

mavenPublishing {
    coordinates("io.github.mrtalhadev.testlib", "TestLib", "1.0")

    pom {
        name.set("My Library")
        description.set("A description of what my library does.")
        inceptionYear.set("2020")
        url.set("https://github.com/mrtalhadev/testlib/")
        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("mrtalhadev")
                name.set("User Name")
                url.set("https://github.com/mrtalhadev/")
            }
        }
        scm {
            url.set("https://github.com/mrtalhadev/testlib/")
            connection.set("scm:git:git://github.com/mrtalhadev/testlib.git")
            developerConnection.set("scm:git:ssh://git@github.com/mrtalhadev/testlib.git")
        }
    }
}

