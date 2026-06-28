// SCA 검증용 fixture — Java + Gradle Kotlin DSL(lockfile-less).
// build-prep의 `gradle dependencies`가 spring-boot 추이 의존성을 펼치는지 검증한다.
plugins {
    java
}

group = "com.example"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web:3.2.0")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa:3.2.0")
    implementation("org.apache.commons:commons-lang3:3.14.0")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.16.0")
    runtimeOnly("com.h2database:h2:2.2.224")
    testImplementation("org.springframework.boot:spring-boot-starter-test:3.2.0")
}
