# Material 3 Widget Styling & Look-and-Feel Plan

This document outlines the styling strategy for widgets in the Framework app, focusing on shapes, borders, shadows, and consistency.

## 1. Core Styling Tokens
We will leverage Material 3 tokens to ensure a professional and unified feel.

| Token | Description | Implementation Target |
| :--- | :--- | :--- |
| **Shapes** | Corner rounding from ExtraSmall (4dp) to ExtraLarge (28dp). | `Shape.kt` (already defined) |
| **Elevation** | Surface tint and shadow depth (Level 0 to 5). | `MaterialTheme.colorScheme.surface` + `Shadow` |
| **Borders** | Thickness (typically 1dp) and colors (`outline`, `outlineVariant`). | Custom modifiers or Component parameters |
| **Typography** | Font weights and sizes for hierarchy. | `Type.kt` |

---

## 2. Widget Styling Checklist

### **A. Input & Selection**
*   **Text Fields (Filled/Outlined)**:
    *   *Rounded Corners*: Use `Medium` shape.
    *   *Borders*: Active uses `primary`, inactive uses `outline`.
*   **Buttons (Elevated/Filled/Tonal/Outlined)**:
    *   *Rounded Corners*: Fully rounded (capsule) or `Large` shape.
    *   *Shadows*: Elevated buttons with Level 1 or 2 shadows.
*   **Selection Controls (Switch, Radio, Checkbox)**:
    *   *Colors*: Direct primary mapping.
*   **Date & Time Pickers**:
    *   *Shapes*: `ExtraLarge` for the dialog surface.

### **B. Containers & Layouts**
*   **Cards (Elevated/Filled/Outlined)**:
    *   *Rounded Corners*: `Large` shape (16dp).
    *   *Shadows*: Elevated cards for "Pop-out" content.
*   **Dialogs & Bottom Sheets**:
    *   *Shapes*: `ExtraLarge` top corners for Bottom Sheets.
    *   *Shadows*: Level 3 elevation to separate from main UI.
*   **Dropdown Menus**:
    *   *Shapes*: `Small` or `Medium` rounding.
    *   *Borders*: Subtle `outlineVariant`.

### **C. Informational**
*   **Chips (Action/Filter/Input)**:
    *   *Shapes*: `Small` (8dp) rounding.
    *   *Borders*: Thin `outline` for non-filled variants.
*   **Lists (ListItem)**:
    *   *Separators*: Use `HorizontalDivider` with `outlineVariant` and 0.5f alpha.
*   **Progress Indicators**:
    *   *Style*: Circular and Linear using primary/secondary colors.

---

## 3. Implementation Strategy

1.  **Centralize Defaults**: Ensure all M3 components in the app reference `MaterialTheme.shapes` and `MaterialTheme.colorScheme` instead of hardcoded values.
2.  **State-Driven Styling**: Borders and elevations should react to interaction states (Hover, Focus, Press) using `InteractionSource`.
3.  **Hierarchy of Surfaces**: Use `surfaceContainerLow` for backgrounds, `surfaceContainer` for sections (like the collapsible settings), and `surfaceContainerHigh` for interactive elements.

---

## 4. Proposed Next Steps
- [ ] Create a "Component Gallery" screen to showcase all styled widgets.
- [ ] Refine `SamTextField` to better match the high-contrast palettes.
- [ ] Implement custom `Shadow` modifiers for more "Professional" soft shadows (beyond standard elevation).
