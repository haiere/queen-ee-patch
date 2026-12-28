plugins {
    // Sesuai template Morphe
    id("app.morphe.patches") version "1.0.0" apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}