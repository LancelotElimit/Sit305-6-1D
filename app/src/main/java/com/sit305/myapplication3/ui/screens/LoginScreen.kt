package com.sit305.myapplication3.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sit305.myapplication3.ui.components.AppTextField
import com.sit305.myapplication3.ui.components.PrimaryAction
import com.sit305.myapplication3.ui.components.ScreenContainer
import com.sit305.myapplication3.ui.components.SecondaryAction
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

@Composable
fun LoginScreen(
    viewModel: LearningAssistantViewModel,
    onLoginSuccess: () -> Unit,
    onRegisterClick: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    ScreenContainer(
        title = "Learning Assistant",
        subtitle = "Sign in to generate a learning task from your interests."
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            AppTextField(username, { username = it }, "Username")
            AppTextField(password, { password = it }, "Password", password = true)
            PrimaryAction(
                label = "Login",
                onClick = {
                    viewModel.login(username)
                    onLoginSuccess()
                },
                enabled = username.isNotBlank() && password.isNotBlank()
            )
            SecondaryAction(label = "Need an account?", onClick = onRegisterClick)
        }
    }
}
