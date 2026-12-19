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
