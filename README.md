# ✅ TodoApp — Android Task Manager

![Platform](https://img.shields.io/badge/Platform-Android-green?logo=android)
![Language](https://img.shields.io/badge/Language-Kotlin-blueviolet?logo=kotlin)
![Architecture](https://img.shields.io/badge/Architecture-MVVM%20%2B%20Clean-blue)
![UI](https://img.shields.io/badge/UI-Jetpack%20Compose-orange)
![Build](https://github.com/YOUR_USERNAME/todo-app-android/actions/workflows/build.yml/badge.svg)

A production-quality Android task manager demonstrating Clean Architecture, MVVM, Jetpack Compose, Room, and Hilt dependency injection.

---

## ✨ Features

- ➕ Add new tasks via a smooth bottom sheet
- ☑️ Toggle task completion with animated checkboxes
- 🗑️ Delete tasks with a single tap
- 💾 Data persists across app restarts (Room SQLite)
- 🎨 Supports dynamic colour (Material You) on Android 12+
- 🌙 Automatic dark/light theme

---

## 🏗️ Architecture

This project follows **Clean Architecture** with three layers strictly separated by responsibility:

```
app/
├── data/                   # Data layer — Room, DAOs, repository implementation
│   ├── local/
│   │   ├── TodoDatabase.kt
│   │   ├── TodoDao.kt
│   │   └── TodoEntity.kt
│   └── repository/
│       └── TodoRepositoryImpl.kt
│
├── domain/                 # Domain layer — pure Kotlin, no Android deps
│   ├── model/
│   │   └── Todo.kt
│   ├── repository/
│   │   └── TodoRepository.kt   ← interface only
│   └── usecase/
│       ├── GetAllTodosUseCase.kt
│       ├── AddTodoUseCase.kt
│       ├── DeleteTodoUseCase.kt
│       └── ToggleTodoUseCase.kt
│
├── presentation/           # Presentation layer — ViewModels + Compose UI
│   ├── TodoViewModel.kt
│   ├── TodoUiState.kt
│   └── TodoListScreen.kt
│
└── di/                     # Hilt dependency injection modules
    └── AppModule.kt
```

**Data flow:**
```
UI (Compose) → ViewModel → UseCase → Repository Interface
                                           ↕
                                    RepositoryImpl → Room DAO → SQLite
```

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Kotlin | 2.0.0 | Primary language |
| Jetpack Compose | BOM 2024.06 | Declarative UI |
| Room | 2.6.1 | Local database |
| Hilt | 2.51.1 | Dependency injection |
| Coroutines + Flow | 1.8.1 | Async & reactive data |
| Material 3 | via Compose BOM | Design system |

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 26+
- JDK 17

### Build & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/todo-app-android.git
   cd todo-app-android
   ```

2. **Open in Android Studio:**
   - Select `File > Open` and choose the project folder
   - Wait for Gradle sync to complete (~2 min first time)

3. **Run the app:**
   - Click **Run ▶** or press `Shift + F10`
   - Select an emulator or connected device (API 26+)

---

## 📸 Screenshots

| Empty State | Task List | Add Task |
|---|---|---|
| *(run the app to generate)* | *(run the app to generate)* | *(run the app to generate)* |

---

## 📐 Key Design Decisions

| Decision | Rationale |
|---|---|
| **Use Cases** | Keeps ViewModel thin; business logic is independently testable |
| **`@Upsert` in DAO** | Handles both insert & update with a single method |
| **`StateFlow` + `combine()`** | Single source of truth UI state, avoids state inconsistencies |
| **KSP over KAPT** | Faster annotation processing for Room and Hilt |
| **`minSdk 26`** | Targets ~95% of active Android devices |

---

## 📄 License

```
MIT License — Free to use and modify.
```
