package sam.dev.framework.core.error

import sam.dev.framework.core.util.UiText
import java.io.IOException

/**
 * Interface for mapping [Throwable] to user-friendly [UiText].
 */
interface ErrorHandler {
    fun getError(throwable: Throwable): UiText
}

/**
 * Basic implementation of [ErrorHandler].
 */
class DefaultErrorHandler : ErrorHandler {
    override fun getError(throwable: Throwable): UiText {
        return when (throwable) {
            is IOException -> UiText.DynamicString("Network error, please check your connection.")
            else -> UiText.DynamicString("Something went wrong. Please try again later.")
        }
    }
}
