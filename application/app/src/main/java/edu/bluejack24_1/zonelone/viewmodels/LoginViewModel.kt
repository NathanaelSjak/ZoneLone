package edu.bluejack24_1.zonelone.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

class LoginViewModel : ViewModel() {

    private val auth: FirebaseAuth by lazy {
        FirebaseAuth.getInstance()
    }

    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState

    fun loginUser(email: String, password: String) {
        if (email.isEmpty()) {
            _loginState.value = LoginState.Error("Email cannot be empty")
            return
        }

        if (!email.contains("@")) {
            _loginState.value = LoginState.Error("Email must be valid")
            return
        }

        if (!email.contains(".com") && !email.contains(".net")) {
            _loginState.value = LoginState.Error("Email domain must be valid")
            return
        }

        if (password.isEmpty()) {
            _loginState.value = LoginState.Error("Password cannot be empty")
            return
        }

        if (password.length < 6) {
            _loginState.value = LoginState.Error("Password must be at least 6 characters long")
            return
        }

        if (!password.any { it.isDigit() } || !password.any { it.isLetter() }) {
            _loginState.value = LoginState.Error("Password must contain at least one letter and one number")
            return
        }

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _loginState.value = LoginState.Success
                } else {
                    _loginState.value = LoginState.Error(task.exception?.message ?: "Login failed")
                }
            }
    }

    fun loginWithGoogle(account: GoogleSignInAccount) {
        val credential: AuthCredential = GoogleAuthProvider.getCredential(account.idToken, null)
        auth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _loginState.value = LoginState.Success
                } else {
                    _loginState.value = LoginState.Error(task.exception?.message ?: "Google Sign-In failed")
                }
            }
    }
}

sealed class LoginState {
    object Success : LoginState()
    data class Error(val message: String) : LoginState()
}
