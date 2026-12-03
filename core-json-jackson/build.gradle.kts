dependencies {
    api(project(":core-json"))
    api(project(":core-base"))
    compileOnly("tools.jackson.core:jackson-databind")

    testImplementation("tools.jackson.core:jackson-databind")
    testImplementation("tools.jackson.module:jackson-module-kotlin")
}
