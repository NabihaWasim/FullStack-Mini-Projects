# AI Text Summarizer

An Android application backed by a Spring Boot REST API that takes long text inputs and generates concise summaries using the Google Gemini API.

## Development & Attribution Note
* **Concept & Architecture:** Original project idea, feature flow, and end-to-end integration designed by me.
* **Implementation:** Built using AI-assisted code generation, focusing on rapid prototyping, prompt-driven development, and integrating a Spring Boot backend with a native Android client.

## Tech Stack
* **Frontend:** Kotlin, Jetpack Compose (Android Studio)
* **Backend:** Java, Spring Boot
* **AI Integration:** Google Gemini API

## Project Structure
* `frontend/` — Android UI (`MainActivity.kt` with Jetpack Compose)
* `backend/` — Spring Boot REST controller, Gemini service integration, and Maven configuration (`pom.xml`)

## How It Works
1. The user enters or pastes long-form text into the Android app.
2. The Kotlin frontend sends the text to the Spring Boot backend endpoint.
3. `GeminiService` forwards the prompt to the Google Gemini API and returns the summarized response to the app UI.
