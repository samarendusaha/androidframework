# Theme Documentation

This directory defines the design system for the application, including colors, typography, shapes, and global configuration.

## Core Files:

### [FrameworkTheme (basic/Theme.kt)](./basic/Theme.kt)
The main entry point for the application's Material 3 theme. It handles:
- Light and Dark mode switching.
- Dynamic color support (Android 12+).
- Custom color schemes (Red, Blue, Green, etc.).
- Injecting `LocalAppWidgetConfig` for component-level customization.

### [Type.kt](./Type.kt)
Defines the standard Typography for the app using the Material 3 `Typography` class.

### [Shape.kt](./Shape.kt)
Defines the corner shapes used across the application.

---

## Configuration & Enums:

### [AppThemeType.kt](./AppThemeType.kt)
Enum defining the available color palettes (Default, Red, Blue, Green, Pink, Yellow, Purple, Orange).

### [ThemeMode.kt](./ThemeMode.kt)
Enum for System, Light, and Dark modes.

### [ContrastLevel.kt](./ContrastLevel.kt)
Enum for Standard, Medium, and High contrast variants of the color schemes.

### [WidgetConfiguration.kt](./WidgetConfiguration.kt)
Defines `AppWidgetConfig`, which allows fine-grained control over component properties like corner radius and borders.

### [DesignerControlConfig.kt](./DesignerControlConfig.kt)
Configuration for the UI elements in the Designer tool.

---

## Color Palettes:
The directories `red/`, `blue/`, `green/`, etc., contain the generated color schemes and specific typography overrides for each theme type.
