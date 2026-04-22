# Task 6.1D - LLM-Enhanced Learning Assistant App

## App Purpose

This Android app is a demo learning assistant for a university assignment. It supports a full student flow from login and topic setup through a generated quiz, feedback, and LLM-style study support.

The app uses dummy data and a mock LLM service so it can run without an API key. The AI layer is separated behind a service and repository so a real backend can be connected later.

## Features

- Login screen with username and password fields.
- Registration screen with username, email confirmation, password confirmation, and phone number.
- Interests setup screen where a student can select up to 10 study topics.
- Home dashboard with selected interests and a generated lesson task.
- Quiz screen with 3 generated sample questions and answer selection.
- Results screen with score summary and feedback for each question.
- Loading, success, and error UI states for AI-generated content.
- Back navigation support through Navigation Compose.

## Screen Flow

1. Login or create an account.
2. Select learning interests.
3. View the generated dashboard task.
4. Open the generated quiz.
5. Answer questions and use LLM support tools.
6. Submit answers and review results.
7. Continue back to a new dashboard task.

## LLM Learning Features Used

The mock LLM service demonstrates these learning-focused utilities:

- Generate a hint for a question.
- Explain why a selected answer is correct or incorrect.
- Create 3 flashcards from the selected lesson topic.

Each LLM feature shows the prompt text, a loading state, and the generated response in the UI.

## Project Structure

- `data/model` - user, quiz, result, flashcard, and AI state models.
- `data/ai` - `LlmService` interface and `MockLlmService` implementation.
- `data/repository` - learning repository for dummy tasks and AI calls.
- `viewmodel` - screen state and app actions.
- `navigation` - Navigation Compose route setup.
- `ui/components` - reusable Compose UI components.
- `ui/screens` - login, registration, interests, home, quiz, and results screens.
- `ui/theme` - Compose Material theme.

## How to Run

1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Select an Android emulator or connected device.
4. Run the `app` configuration.

Command-line build check:

```powershell
.\gradlew.bat assembleDebug
```

The debug build has been verified successfully.
