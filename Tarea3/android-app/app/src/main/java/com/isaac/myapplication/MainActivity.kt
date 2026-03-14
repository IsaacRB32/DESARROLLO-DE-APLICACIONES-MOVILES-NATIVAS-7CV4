package com.isaac.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        supportActionBar?.hide()

        // 1. Referencias a los componentes del XML
        val etUser = findViewById<EditText>(R.id.etUsername)
        val etPass = findViewById<EditText>(R.id.etPassword)
        val btnStatus = findViewById<Button>(R.id.btnCheckStatus)
        val btnReg = findViewById<Button>(R.id.btnRegister)
        val btnLog = findViewById<Button>(R.id.btnLogin)
        val lblStatus = findViewById<TextView>(R.id.lblStatusResult)

        // 2. Acción: Verificar Estado (GET /)
        btnStatus.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val res = RetrofitClient.instance.checkStatus()
                    lblStatus.text = "Servidor: ${res.message}"
                } catch (e: Exception) {
                    lblStatus.text = "Error: Servidor apagado"
                }
            }
        }

        // 3. Acción: Registro (POST /registro)
        btnReg.setOnClickListener {
            val user = etUser.text.toString()
            val pass = etPass.text.toString()

            lifecycleScope.launch {
                try {
                    val response = RetrofitClient.instance.register(UserRequest(user, pass))
                    Toast.makeText(this@MainActivity, response.message, Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this@MainActivity, "Error en registro", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 4. Acción: Login (POST /login)
        btnLog.setOnClickListener {
            val user = etUser.text.toString()
            val pass = etPass.text.toString()

            lifecycleScope.launch {
                try {
                    val response = RetrofitClient.instance.login(UserRequest(user, pass))

                    // --- ESTO ES LO QUE HACE LA NAVEGACIÓN ---
                    val intent = Intent(this@MainActivity, WelcomeActivity::class.java)
                    intent.putExtra("USER_NAME", user) // Le pasamos el nombre a la siguiente pantalla
                    startActivity(intent)
                    // -----------------------------------------

                } catch (e: Exception) {
                    Toast.makeText(this@MainActivity, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}