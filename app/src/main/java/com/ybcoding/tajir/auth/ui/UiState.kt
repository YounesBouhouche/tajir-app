package com.ybcoding.tajir.auth.ui

import com.ybcoding.tajir.core.ui.util.Field
import com.ybcoding.tajir.core.ui.util.InputError

data class UiState(
    val name: String = "",
    val nameError: InputError? = null,
    val email: String = "",
    val emailError: InputError? = null,
    val password: String = "",
    val passwordError: InputError? = null,
    val passwordHidden: Boolean = true,
    val confirmPassword: String = "",
    val confirmPasswordError: InputError? = null,
    val confirmPasswordHidden: Boolean = true,
    val signup: Boolean = true,
    val isLoading: Boolean = false,
    val connectionError: Boolean = false,
    val showResetPasswordSheet: Boolean = false,
    val passwordResetEmail: String = "",
    val passwordResetEmailError: InputError? = null,
    val passwordResetIsLoading: Boolean = false,
)

fun UiState.withError(error: InputError) = copy(
    nameError = if (error.field == Field.FULL_NAME) error else nameError,
    emailError = if (error.field == Field.EMAIL) error else emailError,
    passwordError = if (error.field == Field.PASSWORD) error else passwordError,
    confirmPasswordError = if (error.field == Field.CONFIRM_PASSWORD) error else confirmPasswordError,
)

fun UiState.clearErrors() = copy(
    nameError = null,
    emailError = null,
    passwordError = null,
    confirmPasswordError = null,
)
