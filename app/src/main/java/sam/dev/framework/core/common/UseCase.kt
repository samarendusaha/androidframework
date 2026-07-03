package sam.dev.framework.core.common

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

/**
 * Base class for Use Cases that return a [Flow].
 * 
 * @param P The parameter type.
 * @param R The result type.
 */
abstract class FlowUseCase<in P, out R>(private val dispatcher: DispatcherProvider) {
    operator fun invoke(parameters: P): Flow<R> {
        return execute(parameters)
            .flowOn(dispatcher.io)
    }

    protected abstract fun execute(parameters: P): Flow<R>
}

/**
 * Base class for Use Cases that are executed as a suspend function.
 */
abstract class SuspendUseCase<in P, out R>(private val dispatcher: DispatcherProvider) {
    suspend operator fun invoke(parameters: P): R {
        return kotlinx.coroutines.withContext(dispatcher.io) {
            execute(parameters)
        }
    }

    protected abstract suspend fun execute(parameters: P): R
}
