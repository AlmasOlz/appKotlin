package com.example.myapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp.model.UiState

class MainViewModel : ViewModel() {

    private val _state = MutableLiveData<UiState>()
    val state: LiveData<UiState> get() = _state

    fun calculate(amountStr: String, discountStr: String) {
        val amount = amountStr.toDoubleOrNull()
        val discount = discountStr.toDoubleOrNull()

        if (amount == null || discount == null) {
            _state.value = UiState(errorText = "Мәндерді толтырыңыз", isValid = false)
            return
        }

        if (amount < 0 || discount < 0 || discount > 90) {
            _state.value = UiState(errorText = "Жеңілдік 0-90% аралығында болуы керек", isValid = false)
            return
        }

        val finalSum = amount * (1 - discount / 100)

        _state.value = UiState(
            resultText = "Қорытынды: $finalSum тенге",
            errorText = "",
            isValid = true
        )
    }
}