plugins {
    java
    id("org.springframework.boot") version "3.4.5"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.rikkei"
version = "0.0.1-SNAPSHOT"
description = "Spring AI demo - Switch between Ollama (local) and OpenRouter (cloud)"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

ext {
    // Spring AI BOM - phiên bản stable 1.1.8 (tương thích Spring Boot 3.4.x)
    set("springAiVersion", "1.1.8")
}

dependencyManagement {
    imports {
        // springBom - kiểm soát version tất cả các starter Spring AI
        mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
    }
}

dependencies {
    // Web: chạy app + REST endpoint
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Ollama starter - kết nối model local qua Ollama
    implementation("org.springframework.ai:spring-ai-ollama-spring-boot-starter")

    // OpenAI starter - kết nối OpenRouter (chuẩn tương thích OpenAI)
    implementation("org.springframework.ai:spring-ai-openai-spring-boot-starter")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<Test> {
    useJUnitPlatform()
}