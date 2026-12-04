
plugins {
	java
	id("org.springframework.boot") version "4.1.1"
	id("io.spring.dependency-management") version "1.1.7"
	jacoco
}

group = "com.project.ecommerce"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {

	// Spring Boot Web
	implementation("org.springframework.boot:spring-boot-starter-webmvc")

	// Spring Boot Actuator
	implementation("org.springframework.boot:spring-boot-starter-actuator")

	// Spring Data JPA
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")

	// PostgreSQL Database
	runtimeOnly("org.postgresql:postgresql")

	// Validation
	implementation("org.springframework.boot:spring-boot-starter-validation")

	// Lombok
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")

	// ModelMapper
	implementation("org.modelmapper:modelmapper:3.2.0")

	// Testing
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
	testImplementation("org.springframework.boot:spring-boot-starter-validation-test")

	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

jacoco {
	toolVersion = "0.8.13"
}

tasks.test {
	useJUnitPlatform()

	finalizedBy(tasks.jacocoTestReport)

	failOnNoDiscoveredTests = false
}

tasks.jacocoTestReport {
	dependsOn(tasks.test)

	reports {
		xml.required.set(true)
		xml.outputLocation.set(
			layout.buildDirectory.file("reports/jacoco/test/jacocoTestReport.xml")
		)
		html.required.set(true)
	}
}
