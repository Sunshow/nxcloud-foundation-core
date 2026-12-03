dependencies {
    api(project(":core-base"))
    compileOnly("jakarta.validation:jakarta.validation-api")

    testImplementation("org.hibernate.validator:hibernate-validator")
    testImplementation("org.glassfish.expressly:expressly:6.0.0")
}