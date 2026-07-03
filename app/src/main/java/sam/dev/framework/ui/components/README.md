# UI Components Documentation

This directory contains reusable UI components (widgets) built with Jetpack Compose. These components are designed to be highly customizable via the `AppWidgetConfig` and follow the project's design system.

## Sub-packages:

### `actionbutton/`
- **[SamFloatingActionButton.kt](./actionbutton/SamFloatingActionButton.kt)**: A customizable Floating Action Button.

### `buttons/`
- **[SamButton.kt](./buttons/SamButton.kt)**: Base button implementation.
- **[SamFilledButton.kt](./buttons/SamFilledButton.kt)**: Material 3 Filled Button variant.
- **[SamOutlinedButton.kt](./buttons/SamOutlinedButton.kt)**: Material 3 Outlined Button variant.

### `card/`
- **[SamCard.kt](./card/SamCard.kt)**: Customizable card component with support for different shapes and elevations.

### `checkbox/`
- **[SamCheckbox.kt](./checkbox/SamCheckbox.kt)**: Styled checkbox component.

### `dropdown/`
- **[SamDropDown.kt](./dropdown/SamDropDown.kt)**: Selection menu / Spinner equivalent.

### `filterchip/`
- **[SamFilterChip.kt](./filterchip/SamFilterChip.kt)**: Chips for filtering or selection.

### `picker/`
- **[SamDatePicker.kt](./picker/SamDatePicker.kt)**: Date selection component.
- **[SamTimePicker.kt](./picker/SamTimePicker.kt)**: Time selection component.

### `pswitch/`
- **[SamSwitch.kt](./pswitch/SamSwitch.kt)**: Toggle switch component.

### `text/`
- **[SamTextField.kt](./text/SamTextField.kt)**: Customizable text input field.

### `topbar/`
- **[SamAppTopBar.kt](./topbar/SamAppTopBar.kt)**: Standardized top app bar for the application.

---

## Utilities:
- **[SamWidgetUtils.kt](./SamWidgetUtils.kt)**: Common utility functions for styling and configuring components based on the global widget configuration.
