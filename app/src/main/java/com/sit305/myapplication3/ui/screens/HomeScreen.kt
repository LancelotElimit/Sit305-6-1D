package com.sit305.myapplication3.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sit305.myapplication3.ui.components.FlashcardPanel
import com.sit305.myapplication3.ui.components.PrimaryAction
import com.sit305.myapplication3.ui.components.ScreenContainer
import com.sit305.myapplication3.ui.components.SecondaryAction
import com.sit305.myapplication3.ui.components.SectionCard
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    viewModel: LearningAssistantViewModel,
    onOpenQuiz: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val task = state.currentTask

    ScreenContainer(
        title = "Welcome, ${state.user.username.ifBlank { "Student" }}",
        subtitle = "Your dashboard is ready for a quick learning session."
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionCard("Selected Interests") {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    state.user.interests.forEach { AssistChip(onClick = {}, label = { Text(it) }) }
                }
            }
            if (task != null) {
                SectionCard("Generated Lesson Task") {
                    Text(task.title)
                    Text(task.shortDescription)
                    PrimaryAction(label = "Open Generated Quiz", onClick = onOpenQuiz)
                }
                SectionCard("LLM Feature: Flashcards") {
                    SecondaryAction(label = "Create 3 Flashcards from ${task.topic}", onClick = { viewModel.requestFlashcards(task.topic) })
                    FlashcardPanel(state.flashcardState)
                }
            }
        }
    }
}
