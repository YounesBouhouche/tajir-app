package com.ybcoding.tajir.auth.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.R
import com.ybcoding.tajir.auth.domain.models.ForgotPasswordRequest
import com.ybcoding.tajir.auth.domain.models.LoginRequest
import com.ybcoding.tajir.auth.domain.models.SignupRequest
import com.ybcoding.tajir.auth.domain.use_cases.AuthenticateUseCase
import com.ybcoding.tajir.auth.domain.use_cases.LoginUseCase
import com.ybcoding.tajir.auth.domain.use_cases.ResetPasswordUseCase
import com.ybcoding.tajir.auth.domain.use_cases.SignupUseCase
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import com.ybcoding.tajir.core.ui.util.Event
import com.ybcoding.tajir.core.ui.util.EventBus.sendEvent
import com.ybcoding.tajir.core.ui.util.ValidateInput
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import kotlin.random.Random

class AuthViewModel(
    val login: LoginUseCase,
    val signup: SignupUseCase,
    val resetPassword: ResetPasswordUseCase,
    val authenticate: AuthenticateUseCase,
): ViewModel() {
    private val _state = MutableStateFlow(UiState())
    val state = _state.asStateFlow()

    init {
        onAction(Action.Authenticate)
    }

    fun onAction(action: Action) {
        when (action) {
            Action.Authenticate -> {
                _state.update {
                    it.copy(isLoading = true)
                }
                viewModelScope.launch {
                    authenticate().onSuccess { user ->
                        Timber.tag("AuthViewModel").d("User authenticated: $user")
                        sendEvent(Event.LaunchMainActivity)
                    }.onError { error ->
                        if (error.isConnectionError())
                            _state.update { it.copy(connectionError = true, isLoading = false) }
                    }
                }
            }
            is Action.SetName -> {
                _state.update { it.copy(name = action.name).clearErrors() }
            }
            is Action.SetEmail -> {
                _state.update { it.copy(email = action.email).clearErrors() }
            }
            is Action.SetPassword -> {
                _state.update { it.copy(password = action.password).clearErrors() }
            }
            is Action.SetConfirmPassword -> {
                _state.update { it.copy(confirmPassword = action.confirmPassword).clearErrors() }
            }
            Action.Login -> {
                ValidateInput.validateLogin(
                    _state.value.email,
                    _state.value.password,
                )?.let { error ->
                    _state.update { it.withError(error) }
                    return
                }
                _state.update { it.copy(isLoading = true) }
                viewModelScope.launch {
                    login(
                        LoginRequest(
                            _state.value.email,
                            _state.value.password
                        )
                    )
                        .onSuccess {
                            sendEvent(Event.LaunchMainActivity)
                        }
                    _state.update { it.copy(isLoading = false) }
                }
            }
            Action.SignUp -> {
                ValidateInput.validateSignup(
                    _state.value.email,
                    _state.value.password,
                    _state.value.confirmPassword,
                    _state.value.name,
                )?.let { error ->
                    _state.update {
                        it.clearErrors().withError(error)
                    }
                    return
                }
                _state.update { it.copy(isLoading = true) }
                viewModelScope.launch {
                    signup(
                        SignupRequest(
                            _state.value.name,
                            _state.value.email,
                            _state.value.password,
                            _state.value.confirmPassword,
                        )
                    )
                        .onSuccess {
                            sendEvent(Event.LaunchMainActivity)
                        }
                        .onError {
                            sendEvent(Event.ShowAuthMessage(R.string.error_signup_failed))
                        }
                    _state.update { it.copy(isLoading = false) }
                }
            }
            Action.ResetPassword -> {
                ValidateInput.validateLogin(
                    _state.value.email,
                    _state.value.password,
                )?.let { error ->
                    _state.update { it.clearErrors().withError(error) }
                    return
                }
                viewModelScope.launch {
                    resetPassword(ForgotPasswordRequest(_state.value.email))
                }
            }
            Action.FacebookSignIn -> TODO()
            Action.GoogleSignIn -> TODO()
            Action.HideResetPasswordSheet -> _state.update {
                it.copy(showResetPasswordSheet = false)
            }
            is Action.SetPasswordResetEmail -> _state.update {
                it.copy(passwordResetEmail = action.email).clearErrors()
            }
            Action.ShowResetPasswordSheet -> _state.update {
                it.copy(showResetPasswordSheet = true)
            }
            Action.ToggleConfirmPasswordHidden -> _state.update {
                it.copy(passwordHidden = !it.confirmPasswordHidden)
            }
            Action.TogglePasswordHidden -> _state.update {
                it.copy(passwordHidden = !it.passwordHidden)
            }
            Action.ToggleSignup -> _state.update {
                it.copy(signup = !it.signup)
            }
        }
    }
}