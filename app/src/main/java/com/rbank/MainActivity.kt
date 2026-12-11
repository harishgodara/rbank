package com.rbank

import android.content.Intent
import android.os.Bundle
import androidx.annotation.StringRes
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rbank.feature.cards.CardsRoute
import com.rbank.feature.home.HomeRoute
import com.rbank.feature.login.LoginRoute
import com.rbank.feature.payments.PaymentsRoute
import com.rbank.feature.profile.ProfileRoute
import com.rbank.feature.startup.StartupViewModel
import com.rbank.ui.theme.RBankTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val startupViewModel: StartupViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen().setKeepOnScreenCondition { !startupViewModel.state.value.isReady }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val startup by startupViewModel.state.collectAsStateWithLifecycle()
            if (startup.isReady) {
                RBankTheme {
                    RBankApp(startLoggedIn = startup.isLoggedIn, onLoggedOut = ::restartFresh)
                }
            }
        }
    }

    private fun restartFresh() {
        startActivity(
            Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK),
        )
    }
}

@PreviewScreenSizes
@Composable
fun RBankApp(startLoggedIn: Boolean = false, onLoggedOut: () -> Unit = {}) {
    var isLoggedIn by rememberSaveable { mutableStateOf(startLoggedIn) }

    if (isLoggedIn) {
        MainTabs(onLoggedOut = onLoggedOut)
    } else {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            LoginRoute(
                onLoggedIn = { isLoggedIn = true },
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}

@Composable
private fun MainTabs(onLoggedOut: () -> Unit) {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            it.icon,
                            contentDescription = stringResource(it.label)
                        )
                    },
                    label = { Text(stringResource(it.label)) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            val modifier = Modifier.padding(innerPadding)
            when (currentDestination) {
                AppDestinations.HOME -> HomeRoute(modifier)
                AppDestinations.PAYMENTS -> PaymentsRoute(modifier)
                AppDestinations.CARDS -> CardsRoute(modifier)
                AppDestinations.PROFILE -> ProfileRoute(onLoggedOut = onLoggedOut, modifier = modifier)
            }
        }
    }
}

enum class AppDestinations(
    @StringRes val label: Int,
    val icon: ImageVector,
) {
    HOME(R.string.nav_home, Icons.Default.Home),
    PAYMENTS(R.string.nav_payments, Icons.Default.CurrencyRupee),
    CARDS(R.string.nav_cards, Icons.Default.CreditCard),
    PROFILE(R.string.nav_profile, Icons.Default.AccountBox),
}
