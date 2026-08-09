plugins {
    id("java")
}

group = "ru.netology"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testImplementation("com.codeborne:selenide:6.19.1")
}

tasks.test {
    useJUnitPlatform()

    systemProperty("selenide.headless", System.getProperty("selenide.headless"))

    systemProperty(
        "chromeoptions.prefs",
        System.getProperty(
            "chromeoptions.prefs",
            "profile.password_manager_leak_detection=false"
        )
    )
}