package com.rbank.core.utils

import java.util.Currency
import java.util.Locale

private const val BALANCE_MASK = "••••••"

fun maskBalance(currencyCode: String, locale: Locale = Locale.getDefault()): String {
    val symbol = runCatching { Currency.getInstance(currencyCode).getSymbol(locale) }
        .getOrDefault(currencyCode)
    return symbol + BALANCE_MASK
}
