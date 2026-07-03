package sam.dev.framework.core.network

/**
 * Interface defining the standard network operations for the framework.
 * Interface for network operations.
 */
interface NetworkClient {
    suspend fun <T> get(url: String, headers: Map<String, String> = emptyMap()): T
    suspend fun <T> post(url: String, body: Any, headers: Map<String, String> = emptyMap()): T
}
