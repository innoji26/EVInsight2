package com.innoji.evinsight2.ui.splashScreen

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.innoji.evinsight2.R
import com.innoji.evinsight2.data.repository.AuthRepository
import com.innoji.evinsight2.data.repository.OnBoardingRepository
import com.innoji.evinsight2.databinding.ActivitySplashScreenBinding
import com.innoji.evinsight2.ui.login.LoginActivity
import com.innoji.evinsight2.ui.onboarding.OnBoardingActivity
import com.innoji.evinsight2.util.ThemePreference
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
class SplashScreenActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashScreenBinding
    private lateinit var viewModel: SplashScreenViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemePreference.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val authRepo = AuthRepository()
        val onboardingRepo = OnBoardingRepository(applicationContext)
        viewModel = SplashScreenViewModel(authRepo, onboardingRepo)

        observeState()
        viewModel.checkLoginStatus()
    }

    private fun observeState() {
        lifecycleScope.launch {
            viewModel.splashScreenState.collect { state ->
                when (state) {
                    is SplashScreenState.NavigateToLogin -> {
                        startActivity(Intent(this@SplashScreenActivity, LoginActivity::class.java))
                        finish()
                    }
                    is SplashScreenState.NavigateToOnboarding -> {
                        startActivity(Intent(this@SplashScreenActivity, OnBoardingActivity::class.java))
                        finish()
                    }
                    is SplashScreenState.Error -> {
                        // Optional: tampilkan error ke UI
                    }
                    SplashScreenState.Loading -> {
                        // Optional: tampilkan progress
                    }
                }
            }
        }
    }
}
