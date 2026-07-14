package org.paynetstell.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.paynetstell.app.screens.authentication.ForgotPasswordScreen
import org.paynetstell.app.screens.authentication.LoginScreen
import org.paynetstell.app.screens.authentication.SignUpScreen
import org.paynetstell.app.screens.home.HomeScreen
import org.paynetstell.app.screens.welcome.WelcomeScreen

/**
 * Routes for the PayNetStell application
 */
object PayNetStellDestinations {
    const val WELCOME_ROUTE = "welcome"
    const val LOGIN_ROUTE = "login"
    const val SIGNUP_ROUTE = "signup"
    const val FORGOT_PASSWORD_ROUTE = "forgot_password"
    const val HOME_ROUTE = "home"
}

/**
 * Main navigation component for the PayNetStell application
 * Simple implementation that doesn't rely on Navigation Compose
 * This is a temporary implementation until the dependencies are properly resolved
 */
@Composable
fun PayNetStellNavigation(
    startDestination: String = PayNetStellDestinations.WELCOME_ROUTE
) {
    var currentRoute by remember { mutableStateOf(startDestination) }
    var backStack by remember { mutableStateOf(listOf<String>()) }
    
    fun navigate(route: String) {
        backStack = backStack + currentRoute
        currentRoute = route
    }
    
    fun popBackStack() {
        if (backStack.isNotEmpty()) {
            currentRoute = backStack.last()
            backStack = backStack.dropLast(1)
        }
    }
    
    fun navigateWithPopUp(route: String, popUpTo: String, inclusive: Boolean = false) {
        val index = backStack.indexOf(popUpTo)
        if (index != -1) {
            backStack = if (inclusive) {
                backStack.subList(0, index)
            } else {
                backStack.subList(0, index + 1)
            }
        }
        currentRoute = route
    }
    
    when (currentRoute) {
        PayNetStellDestinations.WELCOME_ROUTE -> {
            WelcomeScreen(
                onGetStartedClick = { navigate(PayNetStellDestinations.SIGNUP_ROUTE) },
                onLoginClick = { navigate(PayNetStellDestinations.LOGIN_ROUTE) }
            )
        }
        PayNetStellDestinations.LOGIN_ROUTE -> {
            LoginScreen(
                onLoginSuccess = { 
                    navigateWithPopUp(
                        PayNetStellDestinations.HOME_ROUTE,
                        PayNetStellDestinations.WELCOME_ROUTE,
                        true
                    )
                },
                onForgotPasswordClick = { navigate(PayNetStellDestinations.FORGOT_PASSWORD_ROUTE) },
                onBackClick = { popBackStack() }
            )
        }
        PayNetStellDestinations.SIGNUP_ROUTE -> {
            SignUpScreen(
                onSignUpSuccess = { 
                    navigateWithPopUp(
                        PayNetStellDestinations.HOME_ROUTE,
                        PayNetStellDestinations.WELCOME_ROUTE,
                        true
                    )
                },
                onBackClick = { popBackStack() }
            )
        }
        PayNetStellDestinations.FORGOT_PASSWORD_ROUTE -> {
            ForgotPasswordScreen(
                onResetRequestSent = { popBackStack() },
                onBackClick = { popBackStack() }
            )
        }
        PayNetStellDestinations.HOME_ROUTE -> {
            HomeScreen()
        }
    }
} 