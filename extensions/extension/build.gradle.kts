plugins {
    id("app.morphe.extension")
}

group = "app.queenmoon.extension"
version = "1.0.0"

extension {
    // Nama file .mpe mengikuti nama modul: extension.mpe
}

android {
    namespace = "queen.moon.extension"
    compileSdk = 34

    defaultConfig {
        minSdk = 21
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // Kelas shared (BaseSettings, BooleanSetting, ...) disediakan oleh plugin.
    // Jika project menyediakan modul shared extension, tambahkan di sini.
    // compileOnly(project(":extensions:shared"))
}
