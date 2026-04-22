package com.sit305.myapplication3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sit305.myapplication3.navigation.LearningAssistantNavHost
import com.sit305.myapplication3.ui.theme.LearningAssistantTheme
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningAssistantTheme {
                val viewModel: LearningAssistantViewModel = viewModel()
                LearningAssistantNavHost(viewModel = viewModel)
            }
        }
    }
}
