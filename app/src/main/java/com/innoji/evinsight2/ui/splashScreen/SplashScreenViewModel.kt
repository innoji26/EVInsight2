package com.innoji.evinsight2.ui.splashScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.innoji.evinsight2.data.repository.AuthRepository
import com.innoji.evinsight2.data.repository.OnBoardingRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SplashScreenViewModel(
    private val authRepository: AuthRepository,
    private val onBoardingRepository: OnBoardingRepository
) : ViewModel() {

    private val _splashScreenState = MutableStateFlow<SplashScreenState>(SplashScreenState.Loading)
    val splashScreenState: StateFlow<SplashScreenState> = _splashScreenState
    private val delayMs: Long = 2000L // bisa disesuaikan

    fun checkLoginStatus() {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                delay(delayMs)
                val user = authRepository.getCurrentUser()
                when {
                    user != null -> SplashScreenState.NavigateToLogin // bisa diganti NavigateToHome jika ada
                    !onBoardingRepository.isOnboardingCompleted() -> SplashScreenState.NavigateToOnboarding
                    else -> SplashScreenState.NavigateToLogin
                }
            }
            _splashScreenState.value = result
        }
    }
}
