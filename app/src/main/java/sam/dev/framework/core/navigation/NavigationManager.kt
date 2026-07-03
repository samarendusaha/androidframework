package sam.dev.framework.core.navigation

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/**
 * A simple navigation manager to decouple ViewModels from the Navigation component.
 */
class NavigationManager {
    private val _commands = MutableSharedFlow<NavigationCommand>(extraBufferCapacity = 1)
    val commands = _commands.asSharedFlow()

    fun navigate(command: NavigationCommand) {
        _commands.tryEmit(command)
    }
}

interface NavigationCommand {
    val destination: String
    val arguments: Map<String, Any> get() = emptyMap()
}

object NavigationDirections {
    val back = object : NavigationCommand {
        override val destination = "back"
    }
}
