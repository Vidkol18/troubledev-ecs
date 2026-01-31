rootProject.name = "net.vidkol"

plugins {
    // See documentation on https://scaffoldit.dev
    id("dev.scaffoldit") version "0.2.2"
}

//
// Automatically configures the builds, but you can switch scripts if you wish!
//
hytale {
    manifest {
        Group = "Vidkol"
        Name = "MiniRPGPlugin"
        Main = "net.vidkol.RpgSystemsTutorial"
        Version = "0.1.0"
        Description = "An ECS plugin following TroubleDEV's tutorial."
        Dependencies = mapOf("Hytale:DamageModule" to "*")
    }
}