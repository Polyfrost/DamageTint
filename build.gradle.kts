plugins {
    id("org.polyfrost.mod")
}

polyfrost {
    oneconfig()
    fabricApi = false
    publishing {
        modrinth { requires("fabric-language-kotlin") }
        curseforge { requires("fabric-language-kotlin") }
    }
}

dependencies {
    polyfrost.propOrNull("deps.cera")?.let { modCompileOnly("maven.modrinth:cera:$it") { isTransitive = false } }
    polyfrost.propOrNull("deps.argentum")?.let { modCompileOnly("maven.modrinth:argentum:$it") { isTransitive = false } }
}
