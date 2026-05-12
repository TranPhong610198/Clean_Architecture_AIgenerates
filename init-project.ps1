param (
    [Parameter(Mandatory=$true)]
    [string]$ProjectName
)

Write-Host "🚀 Creating Clean Architecture project: $ProjectName" -ForegroundColor Green

# Create root directory
New-Item -ItemType Directory -Force -Path $ProjectName | Out-Null
Set-Location -Path $ProjectName

# Create modules
$modules = @("domain", "application", "infrastructure", "presentation")
foreach ($mod in $modules) {
    New-Item -ItemType Directory -Force -Path "$mod/src/main/java/com/$($ProjectName.ToLower())" | Out-Null
    New-Item -ItemType File -Force -Path "$mod/build.gradle" | Out-Null
}

# Create settings.gradle
@"
rootProject.name = '$ProjectName'
include 'domain'
include 'application'
include 'infrastructure'
include 'presentation'
"@ | Out-File -FilePath "settings.gradle" -Encoding UTF8

# Create root build.gradle (basic skeleton)
@"
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.2.4' apply false
    id 'io.spring.dependency-management' version '1.1.4'
}

allprojects {
    group = 'com.$($ProjectName.ToLower())'
    version = '0.0.1-SNAPSHOT'
    java { sourceCompatibility = '17' }
    repositories { mavenCentral() }
}

subprojects {
    apply plugin: 'java'
    apply plugin: 'io.spring.dependency-management'
    dependencyManagement {
        imports { mavenBom org.springframework.boot.gradle.plugin.SpringBootPlugin.BOM_COORDINATES }
    }
}
"@ | Out-File -FilePath "build.gradle" -Encoding UTF8

# Setup domain build.gradle
@"
dependencies {
    // Pure Java. NO Spring, JPA, or external framework annotations.
}
"@ | Out-File -FilePath "domain/build.gradle" -Encoding UTF8

# Setup application build.gradle
@"
dependencies {
    implementation project(':domain')
}
"@ | Out-File -FilePath "application/build.gradle" -Encoding UTF8

# Setup infrastructure build.gradle
@"
dependencies {
    implementation project(':domain')
    implementation project(':application')
    implementation('org.springframework.boot:spring-boot-starter-data-jpa') {
        exclude group: 'org.springframework.boot', module: 'spring-boot-starter-logging'
    }
    implementation 'org.springframework.boot:spring-boot-starter-log4j2'
    runtimeOnly 'com.h2database:h2'
}
"@ | Out-File -FilePath "infrastructure/build.gradle" -Encoding UTF8

# Setup presentation build.gradle
@"
plugins {
    id 'org.springframework.boot'
}
dependencies {
    implementation project(':domain')
    implementation project(':application')
    runtimeOnly project(':infrastructure')
    implementation('org.springframework.boot:spring-boot-starter-web') {
        exclude group: 'org.springframework.boot', module: 'spring-boot-starter-logging'
    }
    implementation 'org.springframework.boot:spring-boot-starter-log4j2'
    implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.3.0'
}
"@ | Out-File -FilePath "presentation/build.gradle" -Encoding UTF8

# Create Main Class
$mainClassPath = "presentation/src/main/java/com/$($ProjectName.ToLower())/Application.java"
$mainClassName = "Application"
@"
package com.$($ProjectName.ToLower());

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class $mainClassName {
    public static void main(String[] args) {
        SpringApplication.run($mainClassName.class, args);
    }
}
"@ | Out-File -FilePath $mainClassPath -Encoding UTF8

Write-Host "✅ Project scaffolded successfully!" -ForegroundColor Green
Write-Host "Next steps:" -ForegroundColor Yellow
Write-Host "1. cd $ProjectName"
Write-Host "2. Copy gradle wrapper (gradlew, gradle folder) into this folder."
