// Top-level build file where you can add configuration options common to all sub-projects/modules.
//plugins {
  //  alias(libs.plugins.android.application) apply false
//    alias(libs.plugins.kotlin.android) apply false
  //  alias(libs.plugins.kotlin.compose) apply false
//}

// Correct content for PROJECT-level build.gradle.kts

plugins {
    // Defines plugins and makes them available to all modules, but doesn't apply them yet.
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}
