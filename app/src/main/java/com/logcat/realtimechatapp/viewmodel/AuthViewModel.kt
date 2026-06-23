package com.logcat.realtimechatapp.viewmodel

import androidx.lifecycle.ViewModel
import com.logcat.realtimechatapp.data.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    fun register(
        name: String,
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.register(
            name,
            email,
            password,
            onResult
        )
    }

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.login(
            email,
            password,
            onResult
        )
    }
}