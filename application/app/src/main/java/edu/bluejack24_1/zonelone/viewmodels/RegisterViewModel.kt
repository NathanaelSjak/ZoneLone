package edu.bluejack24_1.zonelone.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import edu.bluejack24_1.zonelone.models.User

class RegisterViewModel : ViewModel() {

    private val _registrationState = MutableLiveData<RegistrationState>()
    val registrationState: LiveData<RegistrationState> = _registrationState

    private val auth: FirebaseAuth by lazy {
        FirebaseAuth.getInstance()
    }

    fun createUser(email: String, password: String): User {
        val username = email.substringBefore('@')
        return User(username = username, email = email, password = password)
    }

    fun registerUser(user: User, confirmPassword: String) {
        val username = user.username
        val email = user.email
        val password = user.password

        if (!isUsernameValid(username)) {
            _registrationState.value = RegistrationState.Error("Username must be between 3 and 15 characters and contain no spaces or special characters.")
            return
        }

        if (!isPasswordValid(password)) {
            _registrationState.value = RegistrationState.Error("Password must be at least 6 characters and contain both letters and numbers.")
            return
        }

        if (password != confirmPassword) {
            _registrationState.value = RegistrationState.Error("Passwords do not match.")
            return
        }

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _registrationState.value = RegistrationState.Success
                } else {
                    _registrationState.value = RegistrationState.Error(task.exception?.message ?: "Registration failed")
                }
            }
    }

    private fun isUsernameValid(username: String): Boolean {
        return username.isNotEmpty() && username.length in 3..15 && username.all { it.isLetterOrDigit() }
    }

    private fun isPasswordValid(password: String): Boolean {
        val hasLetter = password.any { it.isLetter() }
        val hasDigit = password.any { it.isDigit() }
        return password.length >= 6 && hasLetter && hasDigit
    }
}

sealed class RegistrationState {
    object Success : RegistrationState()
    data class Error(val message: String) : RegistrationState()
}
