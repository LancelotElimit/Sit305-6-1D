package com.sit305.myapplication3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sit305.myapplication3.ui.screens.HomeScreen
import com.sit305.myapplication3.ui.screens.InterestsScreen
import com.sit305.myapplication3.ui.screens.LoginScreen
import com.sit305.myapplication3.ui.screens.QuizScreen
import com.sit305.myapplication3.ui.screens.RegistrationScreen
import com.sit305.myapplication3.ui.screens.ResultsScreen
import com.sit305.myapplication3.viewmodel.LearningAssistantViewModel

@Composable
fun LearningAssistantNavHost(viewModel: LearningAssistantViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = AppRoute.Login.route) {
        composable(AppRoute.Login.route) {
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = { navController.navigate(AppRoute.Interests.route) },
                onRegisterClick = { navController.navigate(AppRoute.Register.route) }
            )
        }
        composable(AppRoute.Register.route) {
            RegistrationScreen(
                viewModel = viewModel,
                onAccountCreated = { navController.navigate(AppRoute.Interests.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(AppRoute.Interests.route) {
            InterestsScreen(
                viewModel = viewModel,
                onNext = {
                    viewModel.completeInterests()
                    navController.navigate(AppRoute.Home.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(AppRoute.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onOpenQuiz = { navController.navigate(AppRoute.Quiz.route) }
            )
        }
        composable(AppRoute.Quiz.route) {
            QuizScreen(
                viewModel = viewModel,
                onSubmit = {
                    viewModel.submitQuiz()
                    navController.navigate(AppRoute.Results.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(AppRoute.Results.route) {
            ResultsScreen(
                viewModel = viewModel,
                onContinue = {
                    viewModel.resetForAnotherAttempt()
                    navController.navigate(AppRoute.Home.route) {
                        popUpTo(AppRoute.Home.route) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
