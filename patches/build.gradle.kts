plugins {
    id("app.morphe.patches")
}

group = "app.queenmoon.patches"
version = "1.0.0"

patches {
    about {
        name = "Queen Moon Patch"
        description = "Patches for Shopee apps (ID/BR/PH/MY/VN)."
        source = "https://github.com/haiere/queen-moon-patch"
        author = "haiere"
    }
    // Extension bundle dijangkau via extendWith("extensions/extension.mpe")
    // dan terdaftar otomatis oleh plugin.
}

dependencies {
    compileOnly(project(":extensions:extension"))
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_11)
