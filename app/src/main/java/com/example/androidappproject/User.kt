package com.example.androidappproject

data class User(
    val username: String ="",
    val email: String ="",
    val password: String ="",
    val phone: String ="",
    val uId: String ?="",
    val type:  String ?= null
)
