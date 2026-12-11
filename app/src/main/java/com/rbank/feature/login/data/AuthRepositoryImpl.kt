package com.rbank.feature.login.data

import android.content.SharedPreferences
import androidx.core.content.edit
import javax.inject.Inject
import javax.inject.Singleton

private const val VALID_USERNAME = "testuser"
private const val VALID_PASSWORD = "Password123"

fun isValidLogin(username: String, password: String): Boolean =
    username == VALID_USERNAME && password == VALID_PASSWORD

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val prefs: SharedPreferences,
) : AuthRepository {

    override fun login(username: String, password: String): Boolean {
        if (!isValidLogin(username, password)) return false
        prefs.edit {
            putString(KEY_USERNAME, username)
            putString(KEY_PASSWORD, password)
        }
        return true
    }

    override fun isLoggedIn(): Boolean = isValidLogin(
        prefs.getString(KEY_USERNAME, null).orEmpty(),
        prefs.getString(KEY_PASSWORD, null).orEmpty(),
    )

    override fun savedUsername(): String? = prefs.getString(KEY_USERNAME, null)

    override fun logout() {
        prefs.edit { clear() }
    }

    private companion object {
        const val KEY_USERNAME = "username"
        const val KEY_PASSWORD = "password"
    }
}
