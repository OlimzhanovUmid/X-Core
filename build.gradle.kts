plugins {
  id(libs.plugins.android.library.get().pluginId)
  id("tgx-module")
}

dependencies {
  implementation(libs.androidx.core.ktx)
}

android {
  namespace = "me.vkryl.core"
}