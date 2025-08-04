plugins {
    id("java")
}

group = "org.support.jetbrains"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

// Define a dedicated integrationTest source set and task
sourceSets {
    create("integrationTest") {
        java.srcDir("src/integrationTest/java")
        resources.srcDir("src/integrationTest/resources")
        compileClasspath += sourceSets.main.get().output + configurations.testRuntimeClasspath.get()
        runtimeClasspath += output + compileClasspath
    }
}


dependencies {
    implementation(project(":api:feature-a-impl"))

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    add("integrationTestImplementation", platform("org.junit:junit-bom:5.10.0"))
    add("integrationTestImplementation", "org.junit.jupiter:junit-jupiter")
}

tasks.register<Test>("integrationTest") {
    description = "Runs the integration tests."
    group = "verification"
    testClassesDirs = sourceSets["integrationTest"].output.classesDirs
    classpath = sourceSets["integrationTest"].runtimeClasspath
    useJUnitPlatform()
    shouldRunAfter(tasks.test)
}

tasks.check {
    dependsOn("integrationTest")
}

tasks.test {
    useJUnitPlatform()
}
