package com.sit305.myapplication3.data.model

data class UserProfile(
    val username: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val interests: List<String> = emptyList()
)

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctAnswer: String
)

data class LearningTask(
    val title: String,
    val topic: String,
    val shortDescription: String,
    val questions: List<QuizQuestion>
)

data class AnswerFeedback(
    val question: QuizQuestion,
    val selectedAnswer: String?,
    val isCorrect: Boolean,
    val explanation: String
)

data class QuizResult(
    val score: Int,
    val total: Int,
    val feedback: List<AnswerFeedback>
)

data class Flashcard(
    val front: String,
    val back: String
)
