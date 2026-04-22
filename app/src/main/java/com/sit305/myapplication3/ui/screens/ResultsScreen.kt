package com.sit305.myapplication3.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import com.sit305.myapplication3.ui.components.SectionCard
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

@Composable
fun ResultsScreen(
    viewModel: LearningAssistantViewModel,
    onContinue: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val result = state.result

    ScreenContainer(title = "Results", subtitle = "Review your score and feedback before continuing.") {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (result != null) {
                SectionCard("Summary") {
                    Text("Score: ${result.score}/${result.total}")
                    Text(if (result.score == result.total) "Excellent work." else "Keep practising. The feedback below shows what to revise.")
                }
                result.feedback.forEachIndexed { index, item ->
                    SectionCard("Question ${index + 1} Feedback") {
                        Text(item.question.question)
                        Text("Your answer: ${item.selectedAnswer ?: "No answer"}")
                        Text("Correct answer: ${item.question.correctAnswer}")
                        Text(if (item.isCorrect) "Result: Correct" else "Result: Needs revision")
                        Text(item.explanation)
                    }
                }
            } else {
                Text("No quiz result is available yet.")
            }
            PrimaryAction(label = "Continue", onClick = onContinue)
            SecondaryAction(label = "Back", onClick = onBack)
        }
    }
}
