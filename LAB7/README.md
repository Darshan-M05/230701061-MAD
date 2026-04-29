# LAB 7: Advanced RecyclerView Use Cases

This Android application demonstrates advanced RecyclerView use cases for students to learn and understand various RecyclerView implementations.

## Features

The app includes the following RecyclerView examples:

### 1. Basic List
- Simple vertical list implementation
- Basic adapter pattern
- Linear layout manager

### 2. Grid Layout
- Grid layout with configurable span count
- Colorful grid items
- Grid layout manager

### 3. Swipe to Dismiss
- Swipe items left or right to remove them
- Undo functionality with Snackbar
- Custom swipe background

### 4. Staggered Grid (Coming Soon)
- Staggered grid layout for varying item heights
- Pinterest-style layout

### 5. Multiple View Types (Coming Soon)
- Different view types in the same RecyclerView
- Multiple ViewHolder implementations

### 6. Drag and Drop (Coming Soon)
- Reorder items by dragging
- ItemTouchHelper implementation

### 7. Expandable Items (Coming Soon)
- Expandable and collapsible list items
- Smooth animations

### 8. Search & Filter (Coming Soon)
- Real-time search functionality
- Filter items based on search query

### 9. Nested RecyclerView (Coming Soon)
- RecyclerView inside another RecyclerView
- Complex list layouts

### 10. Custom Item Animator (Coming Soon)
- Custom add/remove/move animations
- Smooth transitions

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/lab7/
│   │   ├── MainActivity.kt
│   │   ├── adapters/
│   │   │   ├── MainAdapter.kt
│   │   │   ├── BasicListAdapter.kt
│   │   │   ├── GridListAdapter.kt
│   │   │   └── SwipeToDismissAdapter.kt
│   │   ├── examples/
│   │   │   ├── BasicListActivity.kt
│   │   │   ├── GridLayoutActivity.kt
│   │   │   └── SwipeToDismissActivity.kt
│   │   └── models/
│   │       └── RecyclerViewExample.kt
│   ├── res/
│   │   ├── layout/
│   │   ├── values/
│   │   └── drawable/
│   └── AndroidManifest.xml
```

## Learning Objectives

Students will learn:

1. **RecyclerView Basics**: How to set up a basic RecyclerView with adapter and layout manager
2. **Layout Managers**: Different layout managers (Linear, Grid, Staggered)
3. **Adapter Pattern**: Creating custom adapters and ViewHolders
4. **Item Animations**: Built-in and custom animations
5. **Touch Interactions**: Swipe to dismiss, drag and drop
6. **Performance Optimization**: ViewHolder pattern, DiffUtil
7. **Complex Layouts**: Multiple view types, nested RecyclerViews
8. **User Interactions**: Click listeners, long press, search functionality

## Requirements

- Android Studio Arctic Fox or later
- Minimum SDK: API 24 (Android 7.0)
- Target SDK: API 36
- Kotlin programming language

## Usage

1. Clone or download the project
2. Open in Android Studio
3. Build and run the application
4. Navigate through different examples from the main screen
5. Study the code to understand each implementation

## Contributing

This is a learning project. Feel free to:
- Add new RecyclerView examples
- Improve existing implementations
- Add more detailed comments and documentation
- Fix any bugs or issues

## License

This project is for educational purposes. Feel free to use and modify for learning.
