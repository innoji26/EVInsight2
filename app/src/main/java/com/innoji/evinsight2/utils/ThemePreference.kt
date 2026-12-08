package com.innoji.evinsight2.util

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit

class ThemePreference(context: Context) {

    companion object {
        private const val PREF_NAME = "app_theme_pref"
        private const val KEY_IS_DARK_MODE = "is_dark_mode"

        fun applySavedTheme(context: Context) {
            val mode = if (ThemePreference(context).isDarkModeEnabled()) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            AppCompatDelegate.setDefaultNightMode(mode)
        }
    }

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun setDarkModeEnabled(enabled: Boolean) {
        sharedPreferences.edit() { putBoolean(KEY_IS_DARK_MODE, enabled) }
    }

    fun isDarkModeEnabled(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_DARK_MODE, false)
    }
}
