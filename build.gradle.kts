plugins {
    kotlin("jvm") version "2.2.21"
    id("java-library")
    id("com.vanniktech.maven.publish") version "0.35.0"
}

group = "com.rodwan"
version = "0.2.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.20.1")

    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.20.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

// This block explicitly tells the underlying Gradle Signing Plugin (applied automatically by the vanniktech plugin)
// how to load the PGP private key from CI secrets.
signing {
    val signingKey = project.findProperty("signingInMemoryKey") as? String
    val signingPassphrase = project.findProperty("signingPassword") as? String

    signingKey?.let {
        if (it.isNotEmpty()) {
            useInMemoryPgpKeys(it, signingPassphrase)
        }
    }
}

// JitPack and local builds have no signing key, and signAllPublications would otherwise fail publishToMavenLocal.
tasks.withType<Sign>().configureEach {
    enabled = !(project.findProperty("signingInMemoryKey") as? String).isNullOrEmpty()
}

mavenPublishing {
    coordinates("io.github.rodwan-bakkar", "shared-kernel", version.toString())

    pom {
        name.set("Shared Kernel")
        description.set("A shared library")
        inceptionYear.set("2020")
        url.set("https://github.com/Rodwan-Bakkar/shared-kernel")
        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("Rodwan-Bakkar")
                name.set("Rodwan Bakkar")
                url.set("https://github.com/Rodwan-Bakkar/")
            }
        }
        scm {
            url.set("https://github.com/Rodwan-Bakkar/shared-kernel")
            connection.set("scm:git:git://github.com:Rodwan-Bakkar/shared-kernel.git")
            developerConnection.set("scm:git:ssh://git@github.com:Rodwan-Bakkar/shared-kernel.git")
        }
    }
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}

sourceSets {
    main {
        kotlin {
            setSrcDirs(listOf("lib/src/main/kotlin"))
        }
    }
    test {
        kotlin {
            setSrcDirs(listOf("lib/src/test/kotlin"))
        }
    }
}
