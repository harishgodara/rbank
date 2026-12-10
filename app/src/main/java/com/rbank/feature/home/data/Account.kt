package com.rbank.feature.home.data

import kotlinx.serialization.Serializable

@Serializable
data class Account(
    val accountId: String,
    val accountHolder: String,
    val bankName: String,
    val accountType: String,
    val currency: String,
    val currentBalance: Double,
    val availableBalance: Double,
    val summary: AccountSummary,
    val recentTransactions: List<Transaction> = emptyList(),
)

@Serializable
data class AccountSummary(
    val openingBalance: Double,
    val totalCredits: Double,
    val totalDebits: Double,
    val closingBalance: Double,
)

@Serializable
data class Transaction(
    val id: String,
    val date: String,
    val description: String,
    val type: String,
    val amount: Double,
    val balanceAfter: Double,
) {
    val isCredit: Boolean get() = type == "CREDIT"
}
