package com.loginandroid

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class EcommerceActivity : AppCompatActivity() {

    private lateinit var tvUserEmail: TextView
    private lateinit var tvWelcome: TextView
    private lateinit var ivProduct1: ImageView
    private lateinit var ivProduct2: ImageView
    private lateinit var ivProduct3: ImageView
    private lateinit var tvProduct1Name: TextView
    private lateinit var tvProduct2Name: TextView
    private lateinit var tvProduct3Name: TextView
    private lateinit var fabContacts: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ecommerce)

        tvWelcome = findViewById(R.id.tvWelcome)
        tvUserEmail = findViewById(R.id.tvUserEmail)
        ivProduct1 = findViewById(R.id.ivProduct1)
        ivProduct2 = findViewById(R.id.ivProduct2)
        ivProduct3 = findViewById(R.id.ivProduct3)
        tvProduct1Name = findViewById(R.id.tvProduct1Name)
        tvProduct2Name = findViewById(R.id.tvProduct2Name)
        tvProduct3Name = findViewById(R.id.tvProduct3Name)
        fabContacts = findViewById(R.id.fabContacts)

        val userEmail = intent.getStringExtra("USER_EMAIL") ?: "Usuario"
        tvWelcome.text = getString(R.string.welcome_message, userEmail)
        tvUserEmail.text = userEmail

        // Listeners para los productos
        ivProduct1.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("PRODUCT_ID", 1)
            startActivity(intent)
        }

        ivProduct2.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("PRODUCT_ID", 2)
            startActivity(intent)
        }

        ivProduct3.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("PRODUCT_ID", 3)
            startActivity(intent)
        }

        fabContacts.setOnClickListener {
            val intent = Intent(this, ContactsActivity::class.java)
            startActivity(intent)
        }
    }
}

