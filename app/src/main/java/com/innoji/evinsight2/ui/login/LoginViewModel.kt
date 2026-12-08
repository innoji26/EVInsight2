package com.innoji.evinsight2.ui.login

import androidx.lifecycle.ViewModel
import com.innoji.evinsight2.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    sealed class LoginResult {
        data object Idle : LoginResult()
        data object Loading : LoginResult()
        data object Success : LoginResult()
        data class Failure(val message: String) : LoginResult()
    }

    private val _loginResult = MutableStateFlow<LoginResult>(LoginResult.Idle)
    val loginResult: StateFlow<LoginResult> = _loginResult

    fun loginWithGoogle(idToken: String) {
        _loginResult.value = LoginResult.Loading
        repository.signInWithGoogle(idToken)
            .addOnSuccessListener { _loginResult.value = LoginResult.Success }
            .addOnFailureListener { _loginResult.value = LoginResult.Failure(it.message ?: "Login gagal") }
    }

    fun checkCurrentUser() {
        if (repository.getCurrentUser() != null) {
            _loginResult.value = LoginResult.Success
        }
    }

    fun signOut() {
        repository.signOut()
    }
}
