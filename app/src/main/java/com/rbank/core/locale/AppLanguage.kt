package com.rbank.core.locale

import androidx.annotation.StringRes
import com.rbank.R

enum class AppLanguage(val tag: String, @StringRes val label: Int) {
    SYSTEM("", R.string.language_system_default),
    ENGLISH("en", R.string.language_english),
    HINDI("hi", R.string.language_hindi),
}
