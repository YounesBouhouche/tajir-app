package com.ybcoding.tajir.core.ui.util

import android.util.Patterns
import com.ybcoding.tajir.R

object ValidateInput {
    fun validateEmail(email: String): InputError? =
        when {
            email.isBlank() -> {
                InputError.Empty(Field.EMAIL, R.string.error_empty_email)
            }
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                InputError.Invalid(Field.EMAIL, R.string.error_invalid_email)
            }
            else -> null
        }

    fun validateLoginPassword(password: String): InputError? =
        when {
            password.isBlank() -> {
                InputError.Empty(Field.PASSWORD, R.string.error_empty_password)
            }
            password.length < 6 -> {
                InputError.Short(Field.PASSWORD, R.string.error_short_password)
            }
            else -> null
        }

    fun validatePassword(password: String): InputError? =
        when {
            password.isBlank() -> {
                InputError.Empty(Field.PASSWORD, R.string.error_empty_password)
            }
            password.length < 6 -> {
                InputError.Short(Field.PASSWORD, R.string.error_short_password)
            }
            !password.matches(Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{12,}$")) -> {
                InputError.Weak(Field.PASSWORD, R.string.error_weak_password)
            }
            else -> null
        }

    fun validateFullName(fullName: String): InputError? =
        when {
            fullName.isBlank() -> {
                InputError.Empty(Field.FULL_NAME, R.string.error_empty_full_name)
            }
            !fullName.matches(Regex("^[a-zA-Z\\s]+$")) -> {
                InputError.Invalid(Field.FULL_NAME, R.string.error_invalid_full_name)
            }
            else -> null
        }

    fun validateConfirmPassword(password: String, confirmPassword: String): InputError? =
        when {
            confirmPassword.isBlank() -> {
                InputError.Empty(Field.CONFIRM_PASSWORD, R.string.error_empty_confirm_password)
            }
            password != confirmPassword -> {
                InputError.Mismatch(Field.CONFIRM_PASSWORD, R.string.error_password_mismatch)
            }
            else -> null
        }

    fun validateLogin(email: String, password: String): InputError? {
        val emailError = validateEmail(email)
        val passwordError = validateLoginPassword(password)

        return emailError ?: passwordError
    }

    fun validateUpdateProfile(
        fullName: String,
        email: String,
    ): InputError? = validateFullName(fullName) ?: validateEmail(email)

    fun validateSignup(
        email: String,
        password: String,
        confirmPassword: String,
        fullName: String,
    ): InputError? =
        validateFullName(fullName) ?:
        validateEmail(email) ?: validatePassword(password) ?:
        validateConfirmPassword(password, confirmPassword)


    fun validateResetPassword(password: String, confirmPassword: String): InputError? =
        validatePassword(password) ?: validateConfirmPassword(password, confirmPassword)

    fun validateChangePassword(
//        currentPassword: String,
        newPassword: String,
        confirmNewPassword: String,
    ): InputError? =
        validatePassword(newPassword) ?: validateConfirmPassword(newPassword, confirmNewPassword)
}