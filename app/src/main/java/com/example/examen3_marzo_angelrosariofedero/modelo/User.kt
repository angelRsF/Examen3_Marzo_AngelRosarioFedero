package com.example.examen3_marzo_angelrosariofedero.modelo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "users", indices=[Index(value=["email"],unique=true)])
data class User (
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    @ColumnInfo(name = "nombre")
    val nombre: String,
    @ColumnInfo(name = "apellidos")
    val apellidos: String,
    @ColumnInfo(name = "email",)
    val email: String,
    @ColumnInfo(name = "password", defaultValue = "Follower")
    val password: String,
    @ColumnInfo(name = "fotoURI")
    val fotoURI: String,
    @ColumnInfo(name = "rol", defaultValue = "Follower")
    val rol: String,
    @ColumnInfo(name = "latitud")
    val latitud: Double?,
    @ColumnInfo(name = "longitud")
    val longitud: Double?
)