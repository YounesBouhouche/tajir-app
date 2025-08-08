package com.ybcoding.tajir.auth.ui

sealed interface Action {
    data object Authenticate : Action
    data class SetName(val name: String) : Action
    data class SetEmail(val email: String) : Action
    data class SetPassword(val password: String) : Action
    data class SetConfirmPassword(val confirmPassword: String) : Action

    data object Login : Action
    data object SignUp : Action
    data object GoogleSignIn : Action
    data object FacebookSignIn : Action
    data object ResetPassword : Action
    data object ToggleSignup : Action
    data object TogglePasswordHidden : Action
    data object ToggleConfirmPasswordHidden : Action
    data object ShowResetPasswordSheet : Action
    data object HideResetPasswordSheet : Action
    data class SetPasswordResetEmail(val email: String) : Action
}
