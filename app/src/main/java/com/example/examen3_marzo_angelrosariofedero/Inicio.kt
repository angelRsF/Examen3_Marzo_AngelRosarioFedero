package com.example.examen3_marzo_angelrosariofedero

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.examen3_marzo_angelrosariofedero.data.UserDatabase
import com.example.examen3_marzo_angelrosariofedero.databinding.ActivityMainBinding
import com.example.examen3_marzo_angelrosariofedero.repository.UserRepository

class Inicio : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var repository: UserRepository

    companion object {
        const val PREFS_NAME = "user_profile_prefs"
        const val EMAIL_KEY = ""
        const val CONTRASENIA_KEY = ""
    }
    init {
        val database = UserDatabase.getDatabase(applicationContext)
        repository = UserRepository(database.Dao())
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPrefUsuario = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val currentUsurio = sharedPrefUsuario.getString(EMAIL_KEY, "")
        val currentContra = sharedPrefUsuario.getString(CONTRASENIA_KEY,"")

        binding.etEmail.setText(currentUsurio)
        binding.etPassword.setText(currentContra)

        binding.btnLogin.setOnClickListener {
            val usuario = binding.etEmail.text.toString()
            val contrasenia = binding.etPassword.text.toString()


            if (validarUsuario(usuario, contrasenia)) {
                sharedPrefUsuario.edit()
                    .putString(EMAIL_KEY, usuario)
                    .putString(CONTRASENIA_KEY, contrasenia)
                    .apply()

                val intent = Intent(this, Bienvenida::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnRegistro.setOnClickListener {
            val intent = Intent(this, Registro::class.java)
            startActivity(intent)
        }
    }
    private fun validarUsuario(usuarioIn: String, contraseniaIn: String): Boolean {
        return usuarioIn==repository.getUserByEmail(usuarioIn).toString() && contraseniaIn=="demo"
    }
}