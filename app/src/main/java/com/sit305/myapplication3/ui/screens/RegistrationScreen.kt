package com.sit305.myapplication3.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sit305.myapplication3.ui.components.AppTextField
import com.sit305.myapplication3.ui.components.PrimaryAction
import com.sit305.myapplication3.ui.components.ScreenContainer
import com.sit305.myapplication3.ui.components.SecondaryAction
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

@Composable
fun RegistrationScreen(
    viewModel: LearningAssistantViewModel,
    onAccountCreated: () -> Unit,
    onBack: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var confirmEmail by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    val valid = username.isNotBlank() && email.isNotBlank() && email == confirmEmail &&
        password.isNotBlank() && password == confirmPassword && phone.isNotBlank()

    ScreenContainer(title = "Create Account", subtitle = "Use dummy details for the assignment demo.") {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AppTextField(username, { username = it }, "Username")
            AppTextField(email, { email = it }, "Email")
            AppTextField(confirmEmail, { confirmEmail = it }, "Confirm Email")
            AppTextField(password, { password = it }, "Password", password = true)
            AppTextField(confirmPassword, { confirmPassword = it }, "Confirm Password", password = true)
            AppTextField(phone, { phone = it }, "Phone Number")
            if (!valid) {
                Text("Emails and passwords must match before continuing.", color = Color(0xFFB91C1C))
            }
            PrimaryAction(
                label = "Create Account",
                onClick = {
                    viewModel.register(username, email, phone)
                    onAccountCreated()
                },
                enabled = valid
            )
            SecondaryAction(label = "Back to Login", onClick = onBack)
        }
    }
}
