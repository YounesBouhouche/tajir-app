package com.ybcoding.tajir.auth.ui

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes {
    @Serializable
    data object WelcomeScreen: NavRoutes()
    @Serializable
    data object FormScreen: NavRoutes()
    @Serializable
    data object ForgotPassword: NavRoutes()
}