
plugins {
    id("com.gtnewhorizons.gtnhconvention")
}

val envFile = rootProject.file(".env")
val envVars: Map<String, String> = if (envFile.exists()) {
    envFile.readLines()
        .filter { it.isNotBlank() && !it.startsWith("#") }
        .associate {
            val (key, value) = it.split("=", limit = 2)
            key to value
        }
} else emptyMap()

publishing {
    repositories {
        maven {
            url = uri("https://maven.fentanylsolutions.org/releases")
            credentials {
                username = envVars["MAVEN_USER"] ?: System.getenv("MAVEN_USER")
                password = envVars["MAVEN_PASSWORD"] ?: System.getenv("MAVEN_PASSWORD")
            }
        }
    }
}
