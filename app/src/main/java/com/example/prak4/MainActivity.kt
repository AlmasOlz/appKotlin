package com.example.prak4

import android.net.Uri
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import com.example.prak4.viewmodel.MainViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { viewModel.updateAvatar(it) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        val tvName = findViewById<TextView>(R.id.tvUserName)
        val ivAvatar = findViewById<ShapeableImageView>(R.id.ivAvatar)
        val btnEdit = findViewById<MaterialButton>(R.id.btnAction)
        val btnTheme = findViewById<MaterialButton>(R.id.btnToggleTheme)
        viewModel.userName.observe(this) { tvName.text = it }
        viewModel.avatarUri.observe(this) { uri ->
            if (uri != null) ivAvatar.setImageURI(uri)
        }

        ivAvatar.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnEdit.setOnClickListener {
            showEditNameDialog()
        }

        btnTheme.setOnClickListener { viewModel.toggleTheme() }
        viewModel.isDarkMode.observe(this) { isDark ->
            AppCompatDelegate.setDefaultNightMode(
                if (isDark) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
            )
        }
    }

    private fun showEditNameDialog() {
        val editText = EditText(this)
        editText.setText(viewModel.userName.value)

        AlertDialog.Builder(this)
            .setTitle("Изменить имя")
            .setView(editText)
            .setPositiveButton("Сохранить") { _, _ ->
                viewModel.updateName(editText.text.toString())
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}