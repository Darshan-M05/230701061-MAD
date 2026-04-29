# LAB 6 - App Architecture - Persistence

## Overview
This Android application demonstrates three different persistence methods in modern Android app architecture using Jetpack Compose and MVVM pattern.

## Architecture Components Demonstrated

### 1. SharedPreferences
- **Purpose**: Simple key-value storage for primitive data
- **Use Case**: Storing user preferences, settings, or simple data like user names
- **Implementation**: 
  - `AppRepository` handles SharedPreferences operations
  - `MainViewModel` exposes data as LiveData
  - UI updates automatically when data changes

### 2. Internal Storage
- **Purpose**: File-based storage in the app's private directory
- **Use Case**: Storing larger text data, notes, or files that should be private to the app
- **Implementation**:
  - Files are stored in `context.filesDir`
  - Coroutine-based operations for async file I/O
  - Error handling with Result type

### 3. Room Database
- **Purpose**: Structured data storage with SQLite backend
- **Use Case**: Complex data relationships, queries, and large datasets
- **Implementation**:
  - `Task` entity with Room annotations
  - `TaskDao` for database operations
  - `TaskDatabase` with singleton pattern
  - LiveData for reactive UI updates

## Project Structure

```
app/src/main/java/com/example/lab6/
├── data/
│   ├── Task.kt              # Room entity
│   ├── TaskDao.kt           # Room DAO
│   └── TaskDatabase.kt      # Room database
├── repository/
│   └── AppRepository.kt     # Repository pattern implementation
├── viewmodel/
│   └── MainViewModel.kt     # MVVM ViewModel
├── ui/
│   ├── components/
│   │   ├── SharedPreferencesScreen.kt
│   │   ├── InternalStorageScreen.kt
│   │   └── RoomDatabaseScreen.kt
│   ├── screens/
│   │   └── MainScreen.kt    # Main composable screen
│   └── theme/               # Material 3 theme
└── MainActivity.kt          # Main activity
```

## Key Architecture Patterns

### MVVM (Model-View-ViewModel)
- **Model**: Room entities and repository
- **View**: Jetpack Compose UI components
- **ViewModel**: `MainViewModel` handles business logic and data exposure

### Repository Pattern
- Centralizes data operations
- Abstracts data sources (SharedPreferences, files, database)
- Provides clean API for ViewModel

### Dependency Injection
- ViewModel receives repository dependency
- Repository receives Context and CoroutineScope
- Clean separation of concerns

## Features

### SharedPreferences Demo
- Save and retrieve user name
- Clear stored data
- Persistent across app restarts

### Internal Storage Demo
- Save notes to internal files
- Load existing notes
- Delete stored notes
- Error handling for file operations

### Room Database Demo
- Add tasks with title and description
- View list of all tasks
- Delete individual tasks
- Automatic sample data on first launch
- Reactive updates with LiveData

## Learning Outcomes

This app demonstrates:
1. **Data Persistence**: Three different methods for storing data
2. **Architecture Patterns**: MVVM with Repository pattern
3. **Modern Android**: Jetpack Compose, Coroutines, Room
4. **Reactive Programming**: LiveData for UI updates
5. **Error Handling**: Result types for operations
6. **Clean Code**: Separation of concerns and single responsibility

## How to Use

1. **SharedPreferences**: Enter your name and save it. The name persists even after closing the app.
2. **Internal Storage**: Write a note and save it. The note is stored as a file in the app's private directory.
3. **Room Database**: Add tasks with titles and descriptions. Tasks are stored in SQLite database and persist across app sessions.

## Technical Details

- **Minimum SDK**: 24
- **Target SDK**: 36
- **Language**: Kotlin
- **UI**: Jetpack Compose with Material 3
- **Database**: Room with SQLite
- **Asynchronous**: Kotlin Coroutines
- **Architecture**: MVVM with Repository Pattern
