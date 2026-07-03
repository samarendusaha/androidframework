# Application Development Guide

This guide explains how to use the **Framework** structure to build new features in your application.

## 1. Feature Architecture Overview
Each feature should ideally be organized following these layers:
- **UI**: Composables and ViewModels.
- **Domain**: UseCases and Domain Models.
- **Data**: Repositories and Data Sources (API/Database).

---

## 2. Implementing Business Logic (Domain Layer)
Instead of putting logic in the ViewModel, create a `UseCase`.

```kotlin
class GetUserUseCase(
    private val repository: UserRepository,
    dispatcher: DispatcherProvider
) : SuspendUseCase<Unit, Resource<User>>(dispatcher) {

    override suspend fun execute(parameters: Unit): Resource<User> {
        return repository.getUser()
    }
}
```

---

## 3. Managing State (ViewModel Layer)
Use `BaseViewModel` to handle UI state and one-time events.

```kotlin
// 1. Define State
data class ProfileState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val errorMessage: UiText? = null
)

// 2. Define Events (Navigation, Alerts)
sealed class ProfileEvent {
    object NavigateToSettings : ProfileEvent()
}

// 3. Implement ViewModel
class ProfileViewModel(
    private val getUserUseCase: GetUserUseCase,
    private val errorHandler: ErrorHandler
) : BaseViewModel<ProfileState, ProfileEvent>(ProfileState()) {

    fun loadUser() {
        updateState { it.copy(isLoading = true) }
        
        viewModelScope.launch {
            try {
                val result = getUserUseCase(Unit)
                updateState { it.copy(isLoading = false, user = result.data) }
            } catch (e: Exception) {
                updateState { it.copy(
                    isLoading = false, 
                    errorMessage = errorHandler.getError(e) 
                )}
            }
        }
    }
}
```

---

## 4. Handling UI (Compose Layer)
Observe the state and handle events in your Composable.

```kotlin
@Composable
fun ProfileScreen(viewModel: ProfileViewModel) {
    val state by viewModel.uiState.collectAsState()

    // Handle One-time events
    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when(event) {
                is ProfileEvent.NavigateToSettings -> /* Navigate */
            }
        }
    }

    if (state.isLoading) {
        CircularProgressIndicator()
    }

    state.errorMessage?.let {
        Text(text = it.asString()) // UiText used safely
    }
}
```

---

## 5. Navigation
Inject the `NavigationManager` and use it to decouple your ViewModels from the UI.

```kotlin
// In ViewModel
fun onSettingsClicked() {
    navigationManager.navigate(object : NavigationCommand {
        override val destination = "settings"
    })
}

// In MainActivity/NavigationHost
val navManager = // ...
LaunchedEffect(Unit) {
    navManager.commands.collect { command ->
        navController.navigate(command.destination)
    }
}
```

---

## 6. Input Validation
Use the `Validator` engine for clean form handling.

```kotlin
val emailResult = CommonValidators.Email.validate(emailInput)
if (!emailResult.isValid) {
    showError(emailResult.errorMessage)
}
```

---

## 7. Connectivity Awareness
Observe the network state globally or per-screen.

```kotlin
@Composable
fun ConnectivityBanner(networkMonitor: NetworkMonitor) {
    val isOnline by networkMonitor.isOnline.collectAsState(initial = true)
    
    if (!isOnline) {
        Text("No Internet Connection", color = Color.Red)
    }
}
```
