plugins {
    alias(androidx.plugins.library.multi.platform) apply false
    alias(kotlinz.plugins.root.multiplatform) apply false
    alias(kotlinz.plugins.root.serialization) apply false
    alias(kotlinz.plugins.compose) apply false
    alias(kotlinz.plugins.root.compiler.compose) apply false
    alias(kotlinz.plugins.root.android) apply false
    
}

allprojects {
    repositories {
        mavenCentral()
        google()
        maven("https://packages.jetbrains.team/maven/p/cmp/dev")
    }
    group = "tz.co.asoft"
    version = "0.0.0"
}