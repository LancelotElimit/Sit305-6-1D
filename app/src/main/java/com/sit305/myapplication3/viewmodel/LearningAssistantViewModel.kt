package com.sit305.myapplication3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sit305.myapplication3.data.model.AiState
import com.sit305.myapplication3.data.model.AnswerFeedback
import com.sit305.myapplication3.data.model.Flashcard
import com.sit305.myapplication3.data.model.LearningTask
import com.sit305.myapplication3.data.model.QuizQuestion
import com.sit305.myapplication3.data.model.QuizResult
import com.sit305.myapplication3.data.model.UserProfile
import com.sit305.myapplication3.data.repository.LearningRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LearningUiState(
    val user: UserProfile = UserProfile(),
    val availableTopics: List<String> = emptyList(),
    val selectedTopics: List<String> = emptyList(),
    val currentTask: LearningTask? = null,
    val answers: Map<Int, String> = emptyMap(),
    val result: QuizResult? = null,
    val hintState: AiState<String> = AiState.Idle,
    val explanationState: AiState<String> = AiState.Idle,
    val flashcardState: AiState<List<Flashcard>> = AiState.Idle
)

class LearningAssistantViewModel(
    private val repository: LearningRepository = LearningRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        LearningUiState(availableTopics = repository.topics)
    )
    val uiState: StateFlow<LearningUiState> = _uiState.asStateFlow()

    fun login(username: String) {
        val cleanName = username.ifBlank { "Student" }
        _uiState.update { it.copy(user = it.user.copy(username = cleanName)) }
    }

    fun register(username: String, email: String, phoneNumber: String) {
        _uiState.update {
            it.copy(user = UserProfile(username = username.ifBlank { "Student" }, email = email, phoneNumber = phoneNumber))
        }
    }

    fun toggleTopic(topic: String) {
        _uiState.update { state ->
            val topics = state.selectedTopics
            val updated = when {
                topic in topics -> topics - topic
                topics.size < 10 -> topics + topic
                else -> topics
            }
            state.copy(selectedTopics = updated)
        }
    }

    fun completeInterests() {
        _uiState.update { state ->
            val task = repository.generateTask(state.selectedTopics)
            state.copy(
                user = state.user.copy(interests = state.selectedTopics),
                currentTask = task,
                answers = emptyMap(),
                result = null,
                hintState = AiState.Idle,
                explanationState = AiState.Idle,
                flashcardState = AiState.Idle
            )
        }
    }

    fun selectAnswer(questionId: Int, answer: String) {
        _uiState.update { it.copy(answers = it.answers + (questionId to answer)) }
    }

    fun requestHint(question: QuizQuestion) {
        val prompt = "Generate one helpful hint for this quiz question without revealing the answer: ${question.question}"
        _uiState.update { it.copy(hintState = AiState.Loading) }
        viewModelScope.launch {
            runCatching { repository.generateHint(question) }
                .onSuccess { response -> _uiState.update { it.copy(hintState = AiState.Success(prompt, response)) } }
                .onFailure { error -> _uiState.update { it.copy(hintState = AiState.Error(prompt, error.message ?: "Hint generation failed")) } }
        }
    }

    fun requestExplanation(question: QuizQuestion) {
        val answer = _uiState.value.answers[question.id]
        val prompt = "Explain why the selected answer '${answer ?: "none"}' is correct or incorrect for: ${question.question}"
        _uiState.update { it.copy(explanationState = AiState.Loading) }
        viewModelScope.launch {
            runCatching { repository.explainAnswer(question, answer) }
                .onSuccess { response -> _uiState.update { it.copy(explanationState = AiState.Success(prompt, response)) } }
                .onFailure { error -> _uiState.update { it.copy(explanationState = AiState.Error(prompt, error.message ?: "Explanation generation failed")) } }
        }
    }

    fun requestFlashcards(topic: String) {
        val prompt = "Create 3 revision flashcards for the topic: $topic"
        _uiState.update { it.copy(flashcardState = AiState.Loading) }
        viewModelScope.launch {
            runCatching { repository.createFlashcards(topic) }
                .onSuccess { response -> _uiState.update { it.copy(flashcardState = AiState.Success(prompt, response)) } }
                .onFailure { error -> _uiState.update { it.copy(flashcardState = AiState.Error(prompt, error.message ?: "Flashcard generation failed")) } }
        }
    }

    fun submitQuiz() {
        val state = _uiState.value
        val task = state.currentTask ?: return
        val feedback = task.questions.map { question ->
            val selected = state.answers[question.id]
            AnswerFeedback(
                question = question,
                selectedAnswer = selected,
                isCorrect = selected == question.correctAnswer,
                explanation = if (selected == question.correctAnswer) {
                    "Good work. This answer matches the expected concept."
                } else {
                    "The correct answer is '${question.correctAnswer}'. Revisit the task notes and compare the options."
                }
            )
        }
        _uiState.update {
            it.copy(result = QuizResult(score = feedback.count { item -> item.isCorrect }, total = feedback.size, feedback = feedback))
        }
    }

    fun resetForAnotherAttempt() {
        _uiState.update { state ->
            state.copy(
                currentTask = repository.generateTask(state.user.interests),
                answers = emptyMap(),
                result = null,
                hintState = AiState.Idle,
                explanationState = AiState.Idle
            )
        }
    }
}
