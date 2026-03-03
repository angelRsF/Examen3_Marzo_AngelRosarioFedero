package com.example.examen3_marzo_angelrosariofedero.repository

import com.example.examen3_marzo_angelrosariofedero.data.Dao
import com.example.examen3_marzo_angelrosariofedero.modelo.User

class UserRepository (private val Dao: Dao){
    fun getAllUsers(): List<User>{
        return Dao.getAllUsers()
    }

     fun insertUser(user: User) {
        Dao.insertUser(user)
    }

     fun updateUser(user:User) {
        Dao.updateUser(user)
    }

    fun getUserByEmail(email: String){
        Dao.getUserByEmail(email)
    }


}