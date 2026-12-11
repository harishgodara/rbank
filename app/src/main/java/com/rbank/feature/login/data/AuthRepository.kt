package com.rbank.feature.login.data

interface AuthRepository {
    fun login(username: String, password: String): Boolean
    fun isLoggedIn(): Boolean
    fun savedUsername(): String?
    fun logout()
}
