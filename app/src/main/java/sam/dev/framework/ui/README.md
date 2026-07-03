# UI Layer Documentation

This package contains everything related to the User Interface of the application, organized by responsibility.

## Directory Structure:

### [components/](./components/README.md)
Atomic UI elements like buttons, cards, and text fields. These are the building blocks of the app.

### [screens/](./screens/README.md)
The high-level screen compositions and their view logic.

### [theme/](./theme/README.md)
The styling heart of the application, defining colors, typography, shapes, and the global `FrameworkTheme`.

### [framework/util/](./framework/util/README.md)
Design tokens and layout constants (spacing, dimensions, elevation) used across the system.

---

## Design Philosophy:
- **Consistency**: All components should use tokens from `framework/util` and colors/shapes from `theme`.
- **Customizability**: Components should respect the `AppWidgetConfig` provided via `LocalAppWidgetConfig` to allow for runtime styling changes.
- **Preview-Driven**: Every component and screen should have a corresponding preview file for rapid development.
