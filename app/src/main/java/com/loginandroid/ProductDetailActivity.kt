package com.loginandroid

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var ivProduct: ImageView
    private lateinit var tvProductName: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvDescription: TextView
    private lateinit var btnBuy: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // Inicializar componentes (IDs idénticos en portrait y landscape)
        ivProduct = findViewById(R.id.ivProduct)
        tvProductName = findViewById(R.id.tvProductName)
        tvPrice = findViewById(R.id.tvPrice)
        tvDescription = findViewById(R.id.tvDescription)
        btnBuy = findViewById(R.id.btnBuy)

        // Obtener producto del intent
        val productId = intent.getIntExtra("PRODUCT_ID", 1)
        val product = getProductById(productId)

        // Llenar datos en la UI
        ivProduct.setImageResource(product.imageResId)
        tvProductName.text = product.name
        tvPrice.text = "$${"%.2f".format(product.price)}"
        tvDescription.text = product.description

        // Configurar acción del botón
        btnBuy.setOnClickListener {
            val message = getString(R.string.product_added_cart, product.name)
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun getProductById(id: Int): Product {
        // En una app real, esto vendría de una base de datos o API
        val products = listOf(
            Product(1, "Laptop Gaming", 1299.99, "Laptop de alto rendimiento equipada con los últimos procesadores y gráfica dedicada, ideal para gaming pesado y edición de video profesional.", R.drawable.ic_logo),
            Product(2, "Smartphone Premium", 899.99, "Explora la fotografía móvil con su sensor de 108MP. Pantalla AMOLED de 120Hz y batería de larga duración para todo el día.", R.drawable.ic_logo),
            Product(3, "Tablet Profesional", 649.99, "La herramienta perfecta para artistas y profesionales. Compatible con lápiz óptico y teclado magnético.", R.drawable.ic_logo)
        )
        return products.firstOrNull { it.id == id } ?: products[0]
    }
}
