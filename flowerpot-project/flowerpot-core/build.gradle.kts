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
  this.annotationProcessor(libs.lombok)

  this.implementation(libs.spring.boot.starter)
  this.implementation(libs.spring.boot.starter.webmvc)
  this.implementation(libs.spring.boot.starter.data.jdbc)
  this.implementation(libs.spring.boot.starter.liquibase)

  this.implementation(libs.commons.lang3)

  this.compileOnly(libs.lombok)

  this.runtimeOnly(libs.postgresql)


  this.testImplementation(libs.spring.boot.starter.test)

  this.testCompileOnly(libs.lombok)
  this.testAnnotationProcessor(libs.lombok)
}

tasks.compileJava {
  options.compilerArgs.add("--enable-preview")
}

tasks.test {
  this.useJUnitPlatform()
}
