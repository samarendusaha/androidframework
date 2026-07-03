package sam.dev.framework.core.data

import sam.dev.framework.core.common.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Base Repository class to handle API calls safely.
 * Base class for repository implementations.
 */
abstract class BaseRepository {

    suspend fun <T> safeApiCall(apiCall: suspend () -> T): Resource<T> {
        return withContext(Dispatchers.IO) {
            try {
                Resource.Success(apiCall.invoke())
            } catch (throwable: Throwable) {
                Resource.Error(throwable.message ?: "An unknown error occurred")
            }
        }
    }
}
