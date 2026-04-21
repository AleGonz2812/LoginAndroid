package com.loginandroid

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    private lateinit var tilLogin: TextInputLayout
    private lateinit var tilPassword: TextInputLayout
    private lateinit var etLogin: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: MaterialButton
    private lateinit var btnContacts: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        tilLogin = findViewById(R.id.tilLogin)
        tilPassword = findViewById(R.id.tilPassword)
        etLogin = findViewById(R.id.etLogin)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnContacts = findViewById(R.id.btnContacts)

        btnLogin.setOnClickListener {
            if (validateFields()) {
                Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show()
                val intent = Intent(this, EcommerceActivity::class.java)
                intent.putExtra("USER_EMAIL", etLogin.text.toString())
                startActivity(intent)
                finish()
            }
        }

        btnContacts.setOnClickListener {
            val intent = Intent(this, ContactsActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validateFields(): Boolean {
        var isValid = true

        val login = etLogin.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (login.isEmpty()) {
            tilLogin.error = getString(R.string.error_empty_login)
            isValid = false
        } else {
            tilLogin.error = null
        }

        if (password.isEmpty()) {
            tilPassword.error = getString(R.string.error_empty_password)
            isValid = false
        } else {
            tilPassword.error = null
        }

        return isValid
    }
}

