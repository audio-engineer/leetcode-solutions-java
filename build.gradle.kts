import com.github.spotbugs.snom.Effort

plugins {
    java
    checkstyle
    pmd
    id("com.github.spotbugs") version "6.4.8"
}

group = "org.audioengineer"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
        vendor = JvmVendorSpec.ADOPTIUM
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

checkstyle {
    toolVersion = "13.3.0"
}

pmd {
    toolVersion = "7.22.0"
    ruleSetFiles = files("config/pmd/custom-ruleset.xml")
}

spotbugs {
    effort = Effort.MAX
}

tasks.spotbugsMain {
    reports.create("html") {
        required = true
    }
}
