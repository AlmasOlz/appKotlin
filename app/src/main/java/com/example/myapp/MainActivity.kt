package com.example.myapp.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp.databinding.ActivityMainBinding // Если используешь ViewBinding
import com.example.myapp.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels() [cite: 52]

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Подписываемся на изменения состояния [cite: 53]
        viewModel.state.observe(this) { uiState ->
            binding.resultText.text = uiState.resultText [cite: 53]
            binding.errorText.text = uiState.errorText [cite: 53]
        }

        // Слушатель кнопки [cite: 54]
        binding.calcButton.setOnClickListener {
            val amount = binding.amountInput.text.toString()
            val discount = binding.discountInput.text.toString()
            viewModel.calculate(amount, discount) [cite: 54]
        }
    }
}