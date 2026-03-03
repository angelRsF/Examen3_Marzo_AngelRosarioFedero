package com.example.examen3_marzo_angelrosariofedero

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.examen3_marzo_angelrosariofedero.data.UserDatabase
import com.example.examen3_marzo_angelrosariofedero.modelo.User
import com.example.examen3_marzo_angelrosariofedero.repository.UserRepository

class UserViewModel(application: Application): AndroidViewModel(application) {
    private val repository: UserRepository
    val users: List<User>
    init {
        val database = UserDatabase.getDatabase(application)
        repository = UserRepository(database.Dao())
        users=repository.getAllUsers()
    }
}