package com.example.appgreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class RegisterViewModel : ViewModel() {

    var selectedAccountType by mutableStateOf("فلاح")
    var fullName by mutableStateOf("")
    var phone by mutableStateOf("")
    var wilaya by mutableStateOf("")
    var password by mutableStateOf("")
    var isPasswordVisible by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    fun onRegister() {
        if (fullName.isBlank() || phone.isBlank() ||
            wilaya.isBlank() || password.isBlank()) {
            errorMessage = "يرجى ملء جميع الحقول"
            return
        }
        errorMessage = null
    }
}