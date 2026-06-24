import org.springframework.boot.gradle.plugin.SpringBootPlugin

group = "org.pik"
version = "1.0-SNAPSHOT"

plugins {
  java

  this.alias(libs.plugins.spring.boot)
}

repositories {
  this.mavenCentral()
}

java {
  toolchain {
    this.languageVersion = JavaLanguageVersion.of(25)
  }
}

springBoot {
  this.mainClass = "org.pik.FlowerpotCore"
}

dependencies {
  this.implementation(this.platform(SpringBootPlugin.BOM_COORDINATES))

  this.implementation(libs.commons.lang3)
  this.implementation(libs.lombok)

  this.implementation(libs.spring.boot.starter)
  this.implementation(libs.spring.boot.starter.webmvc)

  this.testImplementation(libs.spring.boot.starter.test)
}

tasks.test {
  this.useJUnitPlatform()
}
