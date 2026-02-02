package com.example.prak4.viewmodel

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    private val _userName = MutableLiveData<String>("Олжабай Алмас")
    val userName: LiveData<String> get() = _userName
    private val _avatarUri = MutableLiveData<Uri?>()
    val avatarUri: LiveData<Uri?> get() = _avatarUri

    private val _isDarkMode = MutableLiveData<Boolean>(false)
    val isDarkMode: LiveData<Boolean> get() = _isDarkMode

    fun updateName(newName: String) {
        _userName.value = if (newName.isNotEmpty()) newName else "Без имени"
    }

    fun updateAvatar(uri: Uri) {
        _avatarUri.value = uri
    }

    fun toggleTheme() {
        _isDarkMode.value = !(_isDarkMode.value ?: false)
    }
}