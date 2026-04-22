package com.sit305.myapplication3.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.sit305.myapplication3.ui.components.AiTextPanel
import com.sit305.myapplication3.ui.components.PrimaryAction
import com.sit305.myapplication3.ui.components.ScreenContainer
import com.sit305.myapplication3.ui.components.SecondaryAction
import com.sit305.myapplication3.ui.components.SectionCard
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

@Composable
fun QuizScreen(
    viewModel: LearningAssistantViewModel,
    onSubmit: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val task = state.currentTask

    ScreenContainer(title = task?.title ?: "Quiz", subtitle = "Answer each question, then ask the LLM for targeted help.") {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            task?.questions?.forEachIndexed { index, question ->
                SectionCard("Question ${index + 1}") {
                    Text(question.question)
                    question.options.forEach { option ->
                        androidx.compose.foundation.layout.Row(
                            modifier = Modifier.selectable(
                                selected = state.answers[question.id] == option,
                                onClick = { viewModel.selectAnswer(question.id, option) },
                                role = Role.RadioButton
                            ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = state.answers[question.id] == option,
                                onClick = { viewModel.selectAnswer(question.id, option) }
                            )
                            Text(option)
                        }
                    }
                    SecondaryAction(label = "Generate Hint", onClick = { viewModel.requestHint(question) })
                    SecondaryAction(label = "Explain My Answer", onClick = { viewModel.requestExplanation(question) })
                }
            }
            SectionCard("LLM Prompt and Response") {
                Text("Hint output")
                AiTextPanel(state.hintState, "No hint generated yet.")
                Text("Answer explanation output")
                AiTextPanel(state.explanationState, "No explanation generated yet.")
            }
            PrimaryAction(
                label = "Submit Answers",
                onClick = onSubmit,
                enabled = task != null && state.answers.size == task.questions.size
            )
            SecondaryAction(label = "Back", onClick = onBack)
        }
    }
}
