package com.sit305.myapplication3.data.repository

import com.sit305.myapplication3.data.ai.LlmService
import com.sit305.myapplication3.data.ai.MockLlmService
import com.sit305.myapplication3.data.model.Flashcard
import com.sit305.myapplication3.data.model.LearningTask
import com.sit305.myapplication3.data.model.QuizQuestion

class LearningRepository(
    private val llmService: LlmService = MockLlmService()
) {
    val topics = listOf(
        "Algorithms",
        "Data Structures",
        "Web Development",
        "Testing",
        "Databases",
        "Networking",
        "Cybersecurity",
        "Mobile Development",
        "Cloud Computing",
        "User Experience",
        "Artificial Intelligence",
        "Software Architecture"
    )

    fun generateTask(interests: List<String>): LearningTask {
        val topic = interests.firstOrNull() ?: "Algorithms"
        return LearningTask(
            title = "$topic Practice Quiz",
            topic = topic,
            shortDescription = "A short adaptive lesson task based on your selected interests.",
            questions = questionsFor(topic)
        )
    }

    suspend fun generateHint(question: QuizQuestion): String = llmService.generateHint(question)

    suspend fun explainAnswer(question: QuizQuestion, selectedAnswer: String?): String =
        llmService.explainAnswer(question, selectedAnswer)

    suspend fun createFlashcards(topic: String): List<Flashcard> = llmService.createFlashcards(topic)

    private fun questionsFor(topic: String): List<QuizQuestion> {
        return when (topic) {
            "Data Structures" -> listOf(
                QuizQuestion(1, "Which data structure uses first-in, first-out ordering?", listOf("Stack", "Queue", "Tree"), "Queue"),
                QuizQuestion(2, "Which structure is useful for hierarchical data?", listOf("Graph", "Tree", "Array"), "Tree"),
                QuizQuestion(3, "What is a key advantage of a hash table?", listOf("Fast average lookup", "Sorted traversal", "Fixed ordering"), "Fast average lookup")
            )
            "Mobile Development" -> listOf(
                QuizQuestion(1, "Which Android toolkit is used in this app?", listOf("Jetpack Compose", "Swing", "UIKit"), "Jetpack Compose"),
                QuizQuestion(2, "What does a ViewModel mainly help with?", listOf("Persisting UI state", "Drawing launcher icons", "Signing APKs"), "Persisting UI state"),
                QuizQuestion(3, "Which component handles screen changes here?", listOf("Navigation Compose", "Room", "Retrofit"), "Navigation Compose")
            )
            else -> listOf(
                QuizQuestion(1, "What is the goal of an algorithm?", listOf("Solve a problem step by step", "Store images only", "Replace testing"), "Solve a problem step by step"),
                QuizQuestion(2, "Which notation describes algorithm growth?", listOf("Big O", "HTTP", "SQL"), "Big O"),
                QuizQuestion(3, "What usually makes an algorithm more efficient?", listOf("Fewer unnecessary operations", "More duplicated code", "Ignoring input size"), "Fewer unnecessary operations")
            )
        }
    }
}
