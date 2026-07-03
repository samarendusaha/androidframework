# Core Framework Documentation

This directory contains the foundational components of the application framework. These components are designed to be reusable, testable, and independent of specific features.

## Package: `sam.dev.framework.core.common`

### [BaseViewModel.kt](./common/BaseViewModel.kt)
A base class for all ViewModels to standardize state management and event handling.
- **`uiState`**: A `StateFlow` representing the current UI state.
- **`event`**: A `SharedFlow` for one-time events (like navigation or showing a snackbar).

### [UseCase.kt](./common/UseCase.kt)
Base classes for business logic execution.
- **`FlowUseCase`**: For operations returning a stream of data.
- **`SuspendUseCase`**: For one-shot asynchronous operations.
- **Benefit**: Ensures business logic is executed on the correct dispatcher (IO by default) and remains decoupled from the UI layer.

### [DispatcherProvider.kt](./common/DispatcherProvider.kt)
Provides an abstraction over `Dispatchers`.
- **Why**: Essential for Unit Testing. It allows replacing `Dispatchers.IO` with a `TestDispatcher`.

### [Logger.kt](./common/Logger.kt)
An interface for logging. Included: `AndroidLogger` which wraps `android.util.Log`.

### [Resource.kt](./common/Resource.kt)
A sealed class for wrapping data with its loading status (`Success`, `Error`, `Loading`).

---

## Package: `sam.dev.framework.core.navigation`

### [NavigationManager.kt](./navigation/NavigationManager.kt)
A decoupled navigation handler.
- **Purpose**: Allows ViewModels to trigger navigation without knowing about the `NavController` or the specific Fragment/Activity context.

---

## Package: `sam.dev.framework.core.validation`

### [Validator.kt](./validation/Validator.kt)
Standardized input validation logic.
- **Included**: Validators for Email, Required fields, and Minimum length.
- **Result**: `ValidationResult` provides both a success flag and an optional error message.

---

## Package: `sam.dev.framework.core.network`

### [NetworkMonitor.kt](./network/NetworkMonitor.kt)
Observes the device's internet connectivity status.

### [NetworkClient.kt](./network/NetworkClient.kt)
Interface defining standard network operations (GET, POST).

---

## Package: `sam.dev.framework.core.util`

### [UiText.kt](./util/UiText.kt)
A sealed class to handle text that can be either a hardcoded `String` or a `@StringRes`.

### [Extensions.kt](./util/Extensions.kt)
Common Kotlin extension functions (`showToast`, `Date.format`, `toDate`).

---

## Package: `sam.dev.framework.core.data`

### [BaseRepository.kt](./data/BaseRepository.kt)
A base class for Repository implementations.

### [PreferenceStorage.kt](./data/PreferenceStorage.kt)
Interface and implementation for key-value storage (SharedPreferences).
- **Why**: Standardizes how app settings and small flags are stored.

---

## Package: `sam.dev.framework.core.error`

### [ErrorHandler.kt](./error/ErrorHandler.kt)
Maps exceptions to user-facing messages.
- **Purpose**: Centralizes error handling logic so ViewModels don't have to check `instanceof` multiple Exception types.

---

## Package: `sam.dev.framework.core.external`

### [ExternalLauncher.kt](./external/ExternalLauncher.kt)
Utility for launching external intents.
