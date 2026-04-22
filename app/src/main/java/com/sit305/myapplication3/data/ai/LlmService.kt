package com.sit305.myapplication3.data.ai

import com.sit305.myapplication3.data.model.Flashcard
import com.sit305.myapplication3.data.model.QuizQuestion

interface LlmService {
    suspend fun generateHint(question: QuizQuestion): String
    suspend fun explainAnswer(question: QuizQuestion, selectedAnswer: String?): String
    suspend fun createFlashcards(topic: String): List<Flashcard>
}
