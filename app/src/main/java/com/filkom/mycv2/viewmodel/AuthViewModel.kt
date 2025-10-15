package com.filkom.mycv2.screen.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.filkom.mycv2.data.UserRepository

class AuthViewModel : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            isLoading = true
            delay(1000)

            if (UserRepository.validateLogin(email, password)) {
                onSuccess()
            } else {
                onError("Email atau password salah")
            }

            isLoading = false
        }
    }

    fun daftar(
        nim: String,
        nama: String,
        email: String,
        alamat: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            isLoading = true
            delay(1000)

            if (nim.isNotEmpty() && nama.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                UserRepository.saveUser(nim, nama, email, alamat, password)
                onSuccess()
            } else {
                onError("Semua field wajib diisi")
            }

            isLoading = false
        }
    }
}
