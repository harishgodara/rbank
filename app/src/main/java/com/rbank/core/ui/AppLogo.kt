package com.rbank.core.ui

import androidx.compose.foundation.Image
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.rbank.R

@Composable
fun AppLogo(modifier: Modifier = Modifier, contentDescription: String? = stringResource(R.string.app_name)) {
    Image(
        imageVector = Icons.Default.AccountBalance,
        contentDescription = contentDescription,
        modifier = modifier,
    )
}
