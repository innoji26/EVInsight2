    package com.innoji.evinsight2.ui.splashScreen

    sealed class SplashScreenState {
        data object Loading : SplashScreenState()
        data object NavigateToOnboarding : SplashScreenState()
        data object NavigateToLogin : SplashScreenState()
        data class Error(val message: String) : SplashScreenState()
    }