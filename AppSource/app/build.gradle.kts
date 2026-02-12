plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.cristina.carritocompras"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.cristina.carritocompras"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    implementation("androidx.recyclerview:recyclerview:1.3.2")

    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("com.github.bumptech.glide:glide:4.12.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.12.0")
    implementation("com.google.android.gms:play-services-maps:18.1.0")
    implementation("com.google.android.gms:play-services-location:21.0.1")
    implementation("com.squareup.okhttp3:logging-interceptor:4.9.0")

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}

// JavaDoc generar
//tasks.register<Javadoc>("generarJavadoc") {
//    group = "documentation"
//    description = "Genera la documentación Javadoc ignorando errores de librerías externas."
//
//    setSource(files("${project.projectDir}/src/main/java"))
//    include("**/*.java")
//    outputs.upToDateWhen { false }
//
//    val classpathFiles = mutableListOf<File>()
//    classpathFiles.addAll(android.bootClasspath)
//
//    configurations.findByName("debugCompileClasspath")?.let {
//        classpathFiles.addAll(it.files)
//    }
//    classpath = files(classpathFiles)
//
//    setDestinationDir(file("${project.rootDir}/javadoc"))
//
//    (options as StandardJavadocDocletOptions).apply {
//        encoding = "UTF-8"
//        charSet = "UTF-8"
//        locale = "es_ES"
//
//        addStringOption("Xdoclint:none", "-quiet")
//        addBooleanOption("-ignore-source-errors", true)
//    }
//
//    isFailOnError = false
//}