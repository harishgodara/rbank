package com.rbank.feature.login.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LoginValidationTest {

    @Test
    fun testuserWithPassword123IsValid() {
        assertTrue(isValidLogin("testuser", "Password123"))
    }

    @Test
    fun wrongCredentialsAreInvalid() {
        assertFalse(isValidLogin("testuser", "wrong"))
        assertFalse(isValidLogin("someone", "Password123"))
        assertFalse(isValidLogin("TestUser", "Password123"))
        assertFalse(isValidLogin("", ""))
    }
}
