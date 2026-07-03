package sam.dev.framework

import android.app.Application

/**
 * Base Application class for the framework.
 * This is where you would initialize libraries like Hilt, Timber, etc.
 */
open class BaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialization logic here
    }
}
