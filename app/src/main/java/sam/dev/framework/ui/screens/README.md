# Screens Documentation

This directory contains the top-level screen composables and their associated state management classes.

## Main Screens:

### [HomeScreen.kt](./HomeScreen.kt)
The main entry point of the application UI. It manages the scaffold and navigation between different content sections.

### [HomeContent.kt](./HomeContent.kt)
The primary content area for the Home screen, demonstrating various UI elements.

### [ProfileContent.kt](./ProfileContent.kt)
The content area representing a user profile view.

---

## State Management:

### [HomeUiState.kt](./HomeUiState.kt)
A data class (often used with `mutableStateOf`) that holds the entire UI state for the Home screen, including theme settings and widget configurations.

### [PreviewData.kt](./PreviewData.kt)
Provides mock data and initial states used for Compose Previews and initial app launch.

---

## Designer:

### `designer/`
Contains components and screens for the **Widget Designer** feature, allowing real-time customization of the app's design system:
- **`WidgetDesignerContent.kt`**: Controls for adjusting shapes, colors, and typography.
- **`ComponentGalleryContent.kt`**: A showcase of all available components under the current configuration.
- **`SettingsContent.kt`**: Global app settings like Theme Mode (Light/Dark) and Theme Type (Red, Blue, etc.).

---

## Previews:
Files ending in `Preview.kt` are dedicated to Jetpack Compose Previews, ensuring the UI can be iterated on without running the full app.
