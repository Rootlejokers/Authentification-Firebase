// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:7.3.1") // Vérifiez la version qui correspond à votre projet
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.7.20") // Version Kotlin
        classpath("com.google.gms:google-services:4.3.15") // Firebase
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// Configuration personnalisée du répertoire de build (optionnel)
val newBuildDir: Directory = rootProject.layout.buildDirectory.dir("../../build").get()
rootProject.layout.buildDirectory.set(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.set(newSubprojectBuildDir)
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}