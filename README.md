# Tunisia Heritage Quest - Android Quiz Application

A modern Android quiz application about Tunisian monuments built with Jetpack Compose and MVVM architecture.

## 📋 Project Overview

Tunisia Heritage Quest is an educational and gamified experience designed to promote Tunisian heritage. Users can identify historical monuments through images, competing across multiple difficulty levels with a real-time scoring and timer system.

## 🤖 AI Assistant Contributions

This project was enhanced with the following key features and fixes:

1.  **Bug Fixes**: Resolved critical `Overload resolution ambiguity` errors in the UI layer.
2.  **Image Integration**: Successfully linked 12 high-quality heritage images from resources to the dynamic quiz engine.
3.  **Adaptive Icon**: Designed and implemented a professional Adaptive Launcher Icon featuring a Mediterranean blue background and a golden Roman temple.
4.  **Dark Mode**: Implemented a full Material 3 Dark Theme that automatically adapts to system settings.
5.  **New Category System**: Created a `CategorySelectionScreen` allowing for future expansion into Islamic, Punic, and Modern heritage.
6.  **Architecture & Navigation**: Refactored the navigation graph to support a multi-step user journey (Category -> Difficulty -> Quiz).
7.  **Documentation**: Generated comprehensive Project Reports and updated technical documentation.

## 🏗️ Architecture

### MVVM Pattern
- **View**: Jetpack Compose screens for a reactive UI.
- **ViewModel**: `QuizViewModel` managing state, scoring, and the 15-second countdown timer.
- **Model**: Type-safe data structures (`Question`, `Difficulty`, `Category`).

### Layer Separation
```
data/
  ├── model/          # Question, Difficulty, Category models
  └── repository/     # QuestionRepository (Business Logic)

ui/
  ├── screens/        # CategorySelection, Home, Quiz, Results
  ├── theme/          # Material 3 Theme, Color, Type
  └── viewmodel/      # QuizViewModel

navigation/
  ├── QuizRoute.kt    # Type-safe route definitions
  └── AppNavGraph.kt  # Centralized Navigation Host
```

## 🎨 Features

- **12 Illustrated Questions**: Covering major Roman sites like El Jem, Carthage, and Dougga.
- **Adaptive Timer**: 15 seconds per question with color-coded visual urgency.
- **Dynamic Scoring**: Points are scaled based on difficulty (Easy: 10, Medium: 15, Hard: 25).
- **Material 3 UI**: Full support for Light and Dark modes with a custom Tunisian-inspired color palette.
- **Responsive Design**: Optimized for various screen sizes using Compose layouts.

## 🔄 Navigation Flow

```
CategorySelectionScreen
    ↓ (Select Heritage Type)
HomeScreen (Select Difficulty)
    ↓ (Start Quiz)
QuizScreen (10 Questions)
    ↓ (Complete Quiz)
ResultScreen
    ↓ (Play Again)
CategorySelectionScreen
```

## 🧪 Testing

- **Unit Tests**: `QuizViewModelTest` for core logic and scoring.
- **UI Tests**: `QuizScreenTest` for component verification.
- **Navigation Tests**: `NavigationTest` for verifying the end-to-end user journey.

## 🚀 Getting Started

1. **Open in Android Studio**: `File → Open → LynaAdalet`
2. **Build Project**: `Build → Rebuild Project`
3. **Run App**: Press `Shift + F10` or the Play button.

## 📄 License

MIT License

## 👨‍💻 Author

Developed as a demonstration of high-quality Android development using Jetpack Compose and MVVM.
