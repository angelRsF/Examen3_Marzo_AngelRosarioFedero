package com.example.examen3_marzo_angelrosariofedero

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.examen3_marzo_angelrosariofedero.data.UserDatabase
import com.example.examen3_marzo_angelrosariofedero.databinding.ActivityRegistroBinding
import com.example.examen3_marzo_angelrosariofedero.modelo.User
import com.example.examen3_marzo_angelrosariofedero.repository.UserRepository

class Registro :AppCompatActivity() {
    private lateinit var binding: ActivityRegistroBinding
    private lateinit var nombreUsuario: String
    private lateinit var apellidos:String
    private lateinit var email:String
    private lateinit var rol: String
    private lateinit var contrasenia:String
    private lateinit var uriFoto: String

    private lateinit var repository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val database = UserDatabase.getDatabase(application)
        repository = UserRepository(database.Dao())

        nombreUsuario=binding.etNombre.text.toString()
        apellidos=binding.etApellidos.text.toString()
        email=binding.etEmailRegistro.text.toString()
        rol=binding.etRol.text.toString()
        contrasenia=binding.etContrasenia.text.toString()
        uriFoto=binding.etUriFoto.text.toString()

        binding.btnRegistrarse.setOnClickListener {
            insertarUsurario(nombreUsuario,apellidos,email,rol,contrasenia,uriFoto)
        }
    }

    private fun insertarUsurario(nombreU:String,apellidosU:String,emailU:String,rolU:String,contraseniaU:String,uriFoto:String){
       return repository.insertUser(User(1,nombreU,apellidosU,emailU,contraseniaU, uriFoto,rolU, longitud = 0.0, latitud = 0.0))

    }
}