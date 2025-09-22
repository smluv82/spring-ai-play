plugins {
    kotlin("jvm") version "1.9.25"
    kotlin("plugin.spring") version "1.9.25"
    kotlin("kapt") version "1.9.25"
    id("org.springframework.boot") version "3.5.6"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "me.play"
version = "0.0.1-SNAPSHOT"
description = "spring-ai-play"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

extra["springAiVersion"] = "1.0.2"

val mapstructVersion by extra("1.6.3")
val commonsCollectionVersion by extra("4.4")
val commonsIoVersion by extra("2.17.0")
val kotlinLoggingVersion by extra("3.0.5")

dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
//    implementation("org.springframework.ai:spring-ai-starter-vector-store-redis")

    // spring ai
//    implementation("org.springframework.ai:spring-ai-starter-model-vertex-ai-gemini") // 유료
//    implementation("org.springframework.ai:spring-ai-starter-openai")
    implementation("org.springframework.ai:spring-ai-starter-model-openai:1.0.2")

    // mapStruct
    kapt("org.mapstruct:mapstruct-processor:${mapstructVersion}")
    implementation("org.mapstruct:mapstruct:${mapstructVersion}")

    // commons
    implementation("org.apache.commons:commons-lang3")
    implementation("org.apache.commons:commons-collections4:${commonsCollectionVersion}")
    implementation("commons-io:commons-io:${commonsIoVersion}")
    implementation("commons-validator:commons-validator:1.9.0")

    //logging
    implementation("io.github.microutils:kotlin-logging-jvm:${kotlinLoggingVersion}")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kapt {
    keepJavacAnnotationProcessors = true
    arguments {
        arg("mapstruct.defaultComponentModel", "spring")
        arg("mapstruct.defaultInjectionStrategy", "constructor")
    }
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
