import org.springframework.boot.gradle.plugin.SpringBootPlugin

plugins {
  java

  this.alias(libs.plugins.spring.boot)
}

group = "org.pik"
version = "1.0-SNAPSHOT"

java {
  toolchain {
    this.languageVersion = JavaLanguageVersion.of(25)
  }
}

springBoot {
  this.mainClass = "org.pik.FlowerpotCore"
}

repositories {
  this.mavenCentral()
}

dependencies {
  this.implementation(this.platform(SpringBootPlugin.BOM_COORDINATES))

  this.implementation(libs.spring.boot.starter)
  this.implementation(libs.spring.boot.starter.web)

  this.testImplementation(libs.spring.boot.starter.test)
}

tasks.test {
  this.useJUnitPlatform()
}
