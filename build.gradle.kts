plugins {
    id("org.polyfrost.mod")
    kotlin("jvm")
}

polyfrost {
    oneconfig()
    fabricApi = false
}

dependencies {
    polyfrost.propOrNull("deps.cera")?.let { modCompileOnly("maven.modrinth:cera:$it") { isTransitive = false } }
    polyfrost.propOrNull("deps.argentum")?.let { modCompileOnly("maven.modrinth:argentum:$it") { isTransitive = false } }
}
