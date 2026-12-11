package com.rbank.feature.login.data

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

private const val VALID_USERNAME = "testuser"
private const val VALID_PASSWORD = "Password123"

fun isValidLogin(username: String, password: String): Boolean =
    username == VALID_USERNAME && password == VALID_PASSWORD

@Singleton
class AuthRepository @Inject constructor(
    @ApplicationContext context: Context,
) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun login(username: String, password: String): Boolean {
        if (!isValidLogin(username, password)) return false
        prefs.edit {
            putString(KEY_USERNAME, username)
            putString(KEY_PASSWORD, password)
        }
        return true
    }

    fun isLoggedIn(): Boolean = isValidLogin(
        prefs.getString(KEY_USERNAME, null).orEmpty(),
        prefs.getString(KEY_PASSWORD, null).orEmpty(),
    )

    fun savedUsername(): String? = prefs.getString(KEY_USERNAME, null)

    fun logout() {
        prefs.edit { clear() }
    }

    private companion object {
        const val PREFS_NAME = "auth_prefs"
        const val KEY_USERNAME = "username"
        const val KEY_PASSWORD = "password"
    }
}
