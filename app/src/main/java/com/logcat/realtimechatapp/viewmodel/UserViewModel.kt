package com.logcat.realtimechatapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.logcat.realtimechatapp.data.model.User
import com.logcat.realtimechatapp.data.repository.UserRepository

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    val users = mutableStateListOf<User>()

    init {

        repository.getUsers {

            users.clear()
            users.addAll(it)
        }
    }
}