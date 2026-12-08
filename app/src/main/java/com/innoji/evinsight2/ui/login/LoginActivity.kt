    package com.innoji.evinsight2.ui.login

    import android.content.Intent
    import android.os.Bundle
    import android.util.Log
    import android.widget.Toast
    import androidx.activity.enableEdgeToEdge
    import androidx.appcompat.app.AppCompatActivity
    import androidx.core.view.ViewCompat
    import androidx.core.view.WindowInsetsCompat
    import androidx.credentials.CredentialManager
    import androidx.credentials.CustomCredential
    import androidx.credentials.GetCredentialRequest
    import androidx.credentials.GetCredentialResponse
    import androidx.credentials.exceptions.GetCredentialException
    import androidx.lifecycle.ViewModelProvider
    import androidx.lifecycle.lifecycleScope
    import com.google.android.libraries.identity.googleid.GetGoogleIdOption
    import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
    import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
    import com.innoji.evinsight2.R
    import com.innoji.evinsight2.data.repository.AuthRepository
    import com.innoji.evinsight2.databinding.ActivityLoginBinding
    import com.innoji.evinsight2.ui.home.HomeActivity
    import com.innoji.evinsight2.util.ThemePreference
    import kotlinx.coroutines.launch

    class LoginActivity : AppCompatActivity() {

        private lateinit var binding: ActivityLoginBinding
        private lateinit var viewModel: LoginViewModel

        override fun onCreate(savedInstanceState: Bundle?) {
            ThemePreference.applySavedTheme(this)
            super.onCreate(savedInstanceState)
            binding = ActivityLoginBinding.inflate(layoutInflater)
            setContentView(binding.root)

            val repository = AuthRepository()
            val factory = LoginViewModelFactory(repository)
            viewModel = ViewModelProvider(this, factory)[LoginViewModel::class.java]

            binding.btnSignIn.setOnClickListener {
                startGoogleSignIn()
            }

            observeLoginState()
        }

        private fun startGoogleSignIn() {
            val credentialManager = CredentialManager.create(this)
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(getString(R.string.your_web_client_id))
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            lifecycleScope.launch {
                try {
                    val result = credentialManager.getCredential(
                        request = request,
                        context = this@LoginActivity
                    )
                    handleCredential(result)
                } catch (e: Exception) {
                    Toast.makeText(this@LoginActivity, "Gagal login: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        private fun handleCredential(result: GetCredentialResponse) {
            val credential = result.credential
            if (credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                try {
                    val googleCredential = GoogleIdTokenCredential.createFrom(credential.data)
                    viewModel.loginWithGoogle(googleCredential.idToken)
                } catch (e: GoogleIdTokenParsingException) {
                    Toast.makeText(this, "Token tidak valid", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Jenis credential tidak dikenali", Toast.LENGTH_SHORT).show()
            }
        }

        private fun observeLoginState() {
            lifecycleScope.launch {
                viewModel.loginResult.collect { result ->
                    when (result) {
                        is LoginViewModel.LoginResult.Loading -> {
//                            binding.progressBar.visibility = View.VISIBLE
                            binding.btnSignIn.isEnabled = false
                        }
                        is LoginViewModel.LoginResult.Success -> {
//                            binding.progressBar.visibility = View.GONE
                            startActivity(Intent(this@LoginActivity, HomeActivity::class.java))
                            finish()
                        }
                        is LoginViewModel.LoginResult.Failure -> {
//                            binding.progressBar.visibility = View.GONE
                            Toast.makeText(this@LoginActivity, result.message, Toast.LENGTH_SHORT).show()
                        }
                        LoginViewModel.LoginResult.Idle -> {
//                            binding.progressBar.visibility = View.GONE
                            binding.btnSignIn.isEnabled = true
                        }
                    }
                }
            }
        }

        override fun onStart() {
            super.onStart()
            viewModel.checkCurrentUser()
        }
    }


