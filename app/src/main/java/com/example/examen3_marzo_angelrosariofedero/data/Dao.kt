package com.example.examen3_marzo_angelrosariofedero.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.examen3_marzo_angelrosariofedero.modelo.User


@Dao
interface Dao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
     fun insertUser(user: User)

    @Update
    fun updateUser(user: User)

    @Query("SELECT * FROM users ORDER BY id")
    fun getAllUsers(): List<User>

    @Query("SELECT * FROM users WHERE email = :email")
    fun getUserByEmail(email:String)

}