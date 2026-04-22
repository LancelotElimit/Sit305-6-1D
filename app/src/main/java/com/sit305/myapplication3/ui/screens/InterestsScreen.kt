package com.sit305.myapplication3.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sit305.myapplication3.ui.components.PrimaryAction
import com.sit305.myapplication3.ui.components.ScreenContainer
import com.sit305.myapplication3.ui.components.SecondaryAction
import com.sit305.myapplication3.ui.components.TopicChip
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InterestsScreen(
    viewModel: LearningAssistantViewModel,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    ScreenContainer(
        title = "Choose Interests",
        subtitle = "Select up to 10 topics so the app can generate a focused lesson."
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("${state.selectedTopics.size}/10 selected")
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                state.availableTopics.forEach { topic ->
                    TopicChip(
                        topic = topic,
                        selected = topic in state.selectedTopics,
                        onClick = { viewModel.toggleTopic(topic) }
                    )
                }
            }
            PrimaryAction(label = "Next", onClick = onNext, enabled = state.selectedTopics.isNotEmpty())
            SecondaryAction(label = "Back", onClick = onBack)
        }
    }
}
