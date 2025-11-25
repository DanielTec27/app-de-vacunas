package com.tuempresa.mascotas

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvIrRegistro: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (estaLogueado()) {
            irAMain()
            finish()
            return
        }

        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvIrRegistro = findViewById(R.id.tvIrRegistro)

        btnLogin.setOnClickListener {
            hacerLogin()
        }

        tvIrRegistro.setOnClickListener {
            Toast.makeText(this, "Pantalla de registro (por implementar)", Toast.LENGTH_SHORT).show()
        }
    }

    private fun hacerLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (!validarCampos(email, password)) return

        if (email == "demo@correo.com" && password == "123456") {
            guardarSesion(email)
            Toast.makeText(this, "Bienvenido $email", Toast.LENGTH_SHORT).show()
            irAMain()
            finish()
        } else {
            Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validarCampos(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            etEmail.error = "Ingresa tu correo"
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Correo no válido"
            return false
        }
        if (password.isEmpty()) {
            etPassword.error = "Ingresa tu contraseña"
            return false
        }
        if (password.length < 6) {
            etPassword.error = "Mínimo 6 caracteres"
            return false
        }
        return true
    }

    private fun guardarSesion(email: String) {
        val prefs = getSharedPreferences("sesion_mascotas", Context.MODE_PRIVATE)
        prefs.edit()
            .putBoolean("logueado", true)
            .putString("email", email)
            .apply()
    }

    private fun estaLogueado(): Boolean {
        val prefs = getSharedPreferences("sesion_mascotas", Context.MODE_PRIVATE)
        return prefs.getBoolean("logueado", false)
    }

    private fun irAMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}
