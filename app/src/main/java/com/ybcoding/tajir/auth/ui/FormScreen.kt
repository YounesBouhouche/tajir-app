package com.ybcoding.tajir.auth.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ToggleButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.MyTextField
import com.ybcoding.tajir.core.ui.composables.PasswordTextField
import com.ybcoding.tajir.core.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun FormScreen(
    state: UiState,
    onAction: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    val size = ButtonDefaults.MediumContainerHeight
    val smallSize = ButtonDefaults.ExtraSmallContainerHeight
    Surface(modifier.fillMaxSize()) {
        Column(
            modifier = modifier
                .verticalScroll(rememberScrollState())
                .padding(16.dp, 32.dp)
                .imePadding()
                .systemBarsPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically),
        ) {
            Text(
                text =
                    stringResource(
                    if (state.signup) R.string.signup_text
                        else R.string.login_text
                    ),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = MaterialTheme.typography.headlineMedium.fontWeight,
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 32.dp),
            )
            Surface(
                Modifier.fillMaxWidth().padding(top = 24.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(100),
            ) {
                FlowRow(
                    Modifier
                        .padding(8.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    repeat(2) {
                        val checked = if (it == 0) state.signup else !state.signup
                        ToggleButton(
                            checked = checked,
                            onCheckedChange = { onAction(Action.ToggleSignup) },
                            shapes =
                                if (it == 0)
                                    ButtonGroupDefaults.connectedLeadingButtonShapes()
                                else  ButtonGroupDefaults.connectedTrailingButtonShapes(),
                            modifier = Modifier
                                .heightIn(ButtonDefaults.MediumContainerHeight)
                                .semantics { role = Role.RadioButton }
                                .weight(1f),
                            contentPadding = ButtonDefaults
                                .contentPaddingFor(ButtonDefaults.MediumContainerHeight),
                        ) {
                            Text(
                                if (it == 0) stringResource(R.string.sign_up)
                                else stringResource(R.string.login),
                                style = ButtonDefaults.textStyleFor(ButtonDefaults.MediumContainerHeight),
                            )
                        }
                    }
                }
            }
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            ) {
                AnimatedVisibility(state.signup) {
                    MyTextField(
                        state.name,
                        onValueChange = { onAction(Action.SetName(it)) },
                        error = state.nameError,
                        label = stringResource(R.string.name),
                        placeholder = stringResource(R.string.name_placeholder),
                        leadingIcon = Icons.Default.Person,
                        modifier = Modifier.fillMaxWidth(),
                        autoCompleteContentType = ContentType.PersonFullName
                    )
                }
                MyTextField(
                    state.email,
                    onValueChange = { onAction(Action.SetEmail(it)) },
                    error = state.emailError,
                    label = stringResource(R.string.email),
                    placeholder = stringResource(R.string.email_placeholder),
                    leadingIcon = Icons.Default.Email,
                    modifier = Modifier.fillMaxWidth(),
                    autoCompleteContentType = ContentType.EmailAddress + ContentType.Username
                )
                Column(
                    modifier = modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
                ) {
                    PasswordTextField(
                        state.password,
                        onValueChange = { onAction(Action.SetPassword(it)) },
                        passwordHidden = state.passwordHidden,
                        onPasswordHiddenChange = { onAction(Action.TogglePasswordHidden) },
                        error = state.passwordError,
                        label = stringResource(R.string.password),
                        placeholder = stringResource(R.string.password_placeholder),
                        leadingIcon = Icons.Default.Key,
                        modifier = Modifier.fillMaxWidth(),
                        autoCompleteContentType = ContentType.Password + ContentType.NewPassword
                    )
                    AnimatedVisibility(!state.signup) {
                        TextButton(
                            onClick = {
                            },
                            modifier = Modifier.heightIn(smallSize),
                            contentPadding = ButtonDefaults.contentPaddingFor(smallSize),
                        ) {
                            Text(
                                stringResource(R.string.forgot_password),
                                style = ButtonDefaults.textStyleFor(smallSize)
                            )
                        }
                    }
                }
                AnimatedVisibility(state.signup) {
                    PasswordTextField(
                        state.confirmPassword,
                        onValueChange = { onAction(Action.SetConfirmPassword(it)) },
                        passwordHidden = state.confirmPasswordHidden,
                        onPasswordHiddenChange = { onAction(Action.TogglePasswordHidden) },
                        error = state.confirmPasswordError,
                        label = stringResource(R.string.confirm_password),
                        placeholder = stringResource(R.string.confirm_password_placeholder),
                        leadingIcon = Icons.Default.Key,
                        modifier = Modifier.fillMaxWidth(),
                        autoCompleteContentType = ContentType.Password + ContentType.NewPassword
                    )
                }
            }
            ExpressiveButton(
                text = stringResource(R.string.submit),
                size = size,
                modifier = Modifier.fillMaxWidth(.75f),
            ) {
                onAction(
                    if (state.signup) Action.SignUp
                    else Action.Login
                )
            }
        }
    }
}

@Preview
@Composable
private fun FormScreenPreview() {
    var state by remember {
        mutableStateOf(UiState())
    }
    AppTheme {
        FormScreen(state, {
            if (it is Action.ToggleSignup) state = state.copy(signup = !state.signup)
        })
    }
}