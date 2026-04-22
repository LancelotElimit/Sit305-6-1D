package com.sit305.myapplication3.data.ai

import com.sit305.myapplication3.data.model.Flashcard
import com.sit305.myapplication3.data.model.QuizQuestion
import kotlinx.coroutines.delay

class MockLlmService : LlmService {
    override suspend fun generateHint(question: QuizQuestion): String {
        delay(800)
        return "Hint: Look for the option that best matches the core idea in the question. For this one, focus on '${question.correctAnswer.take(30)}'."
    }

    override suspend fun explainAnswer(question: QuizQuestion, selectedAnswer: String?): String {
        delay(900)
        return if (selectedAnswer == question.correctAnswer) {
            "Correct. '$selectedAnswer' fits because it directly answers: ${question.question}"
        } else {
            "Not quite. You chose '${selectedAnswer ?: "no answer"}', but the best answer is '${question.correctAnswer}'. Review the keyword in the question and compare each option carefully."
        }
    }

    override suspend fun createFlashcards(topic: String): List<Flashcard> {
        delay(1000)
        return listOf(
            Flashcard("$topic: key idea", "Explain the main concept in one sentence and give one example."),
            Flashcard("$topic: common mistake", "Watch for confusing definitions with implementation details."),
            Flashcard("$topic: exam tip", "Practise by explaining the concept, then solving one short applied question.")
        )
    }
}
