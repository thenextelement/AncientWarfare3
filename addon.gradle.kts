// src/api/java holds compile-only stubs for optional mods without a Maven artifact (QuiverBow). Never shipped.
the<SourceSetContainer>().named("main") { java.srcDir("src/api/java") }

tasks.withType<Jar>().configureEach { exclude("com/domochevsky/**") }

tasks.withType<JavaExec>().configureEach {
    if (name.startsWith("runServer")) {
        doFirst("stripClientOnlyMods") {
            // Declared inside the action so the configuration cache can serialize it
            val clientOnlyModIds = listOf("angelica", "ModularUI2")
            classpath = classpath.filter { file ->
                clientOnlyModIds.none { file.name.contains(it, ignoreCase = true) }
            }
        }
    }
}
