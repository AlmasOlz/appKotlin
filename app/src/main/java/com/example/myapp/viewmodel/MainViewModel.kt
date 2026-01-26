package com.example.myapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp.model.UiState

class MainViewModel : ViewModel() {

    // Внутренняя переменная для изменения состояния [cite: 46, 50]
    private val _state = MutableLiveData<UiState>()
    // Публичная LiveData, которую будет "слушать" Activity [cite: 46]
    val state: LiveData<UiState> get() = _state

    fun calculate(amountStr: String, discountStr: String) {
        val amount = amountStr.toDoubleOrNull() [cite: 48]
        val discount = discountStr.toDoubleOrNull() [cite: 48]

        // 1. Валидация [cite: 20, 49]
        if (amount == null || discount == null) {
            _state.value = UiState(errorText = "Пожалуйста, заполните все поля")
            return
        }

        if (amount < 0) {
            _state.value = UiState(errorText = "Сумма не может быть отрицательной")
            return
        }

        if (discount < 0 || discount > 90) {
            _state.value = UiState(errorText = "Скидка должна быть от 0 до 90%")
            return
        }

        // 2. Расчет [cite: 19, 49]
        val finalAmount = amount * (1 - discount / 100)

        // 3. Обновление состояния [cite: 50]
        _state.value = UiState(
            resultText = "Итого: %.2f тенге".format(finalAmount),
            errorText = "",
            isValid = true
        )
    }
}