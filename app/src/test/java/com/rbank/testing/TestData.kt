package com.rbank.testing

import com.rbank.feature.home.data.BankAccount
import com.rbank.feature.home.data.Customer
import com.rbank.feature.home.data.Dashboard

val sampleCustomer = Customer(name = "Test User", username = "testuser", email = "test@example.com")

val sampleDashboard = Dashboard(
    customer = sampleCustomer,
    accounts = listOf(
        BankAccount(id = "1", type = "Savings", number = "1234567890", balance = 1500.0, currency = "USD"),
    ),
)
