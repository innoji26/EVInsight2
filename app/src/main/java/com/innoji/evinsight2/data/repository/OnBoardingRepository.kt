package com.innoji.evinsight2.data.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.innoji.evinsight2.R
import com.innoji.evinsight2.data.model.OnboardingItem

class OnBoardingRepository(context: Context) {

    companion object {
        private const val PREF_NAME = "app_preferences"
        private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
    }

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun isOnboardingCompleted(): Boolean {
        return sharedPreferences.getBoolean(KEY_ONBOARDING_COMPLETED, false)
    }

    fun setOnboardingCompleted(completed: Boolean) {
        sharedPreferences.edit { putBoolean(KEY_ONBOARDING_COMPLETED, completed) }
    }

    fun getOnboardingData(): List<OnboardingItem> {
        return listOf(
            OnboardingItem(
                imageRes = R.drawable.img_knowledge_ev,
                title = "Knowledge",
                description = "Mengetahui informasi seputar kendaraan listrik seperti sejarah, teknologi, dan informasi lainnya"
            ),
            OnboardingItem(
                imageRes = R.drawable.img_charging,
                title = "Nearby Charging Station",
                description = "Mengetahui lokasi charging station terdekat dari lokasi kita"
            ),
            OnboardingItem(
                imageRes = R.drawable.img_cost_travel,
                title = "Cost Travel",
                description = "Mengetahui perbandingan biaya yang digunakan dalam perjalanan"
            )
        )
    }
}
