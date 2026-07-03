package sam.dev.framework.core.data

import android.content.Context
import android.content.SharedPreferences

/**
 * Interface for simple key-value storage.
 */
interface PreferenceStorage {
    fun getString(key: String, defaultValue: String? = null): String?
    fun setString(key: String, value: String)
    fun getBoolean(key: String, defaultValue: Boolean = false): Boolean
    fun setBoolean(key: String, value: Boolean)
    fun clear()
}

/**
 * [SharedPreferences] implementation of [PreferenceStorage].
 */
class SharedPrefStorage(context: Context) : PreferenceStorage {
    
    private val prefs: SharedPreferences = context.getSharedPreferences(
        "app_prefs",
        Context.MODE_PRIVATE
    )

    override fun getString(key: String, defaultValue: String?): String? {
        return prefs.getString(key, defaultValue)
    }

    override fun setString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    override fun getBoolean(key: String, defaultValue: Boolean): Boolean {
        return prefs.getBoolean(key, defaultValue)
    }

    override fun setBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    override fun clear() {
        prefs.edit().clear().apply()
    }
}
