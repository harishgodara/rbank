package com.rbank.feature.home.data

import kotlinx.serialization.Serializable

@Serializable
data class Dashboard(
    val customer: Customer,
    val accounts: List<BankAccount> = emptyList(),
)

@Serializable
data class Customer(
    val name: String,
    val username: String,
    val email: String,
)

@Serializable
data class BankAccount(
    val id: String,
    val type: String,
    val number: String,
    val balance: Double,
    val currency: String,
) {
    val maskedNumber: String get() = "•••• " + number.takeLast(4)
}
