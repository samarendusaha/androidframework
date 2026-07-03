package sam.dev.framework.core.validation

import android.util.Patterns

/**
 * Result of a validation operation.
 */
data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String? = null
)

/**
 * Interface for input validators.
 */
interface Validator<T> {
    fun validate(input: T): ValidationResult
}

/**
 * Common validation rules.
 */
object CommonValidators {
    
    val Email = object : Validator<String> {
        override fun validate(input: String): ValidationResult {
            return if (input.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(input).matches()) {
                ValidationResult(true)
            } else {
                ValidationResult(false, "Invalid email address")
            }
        }
    }

    fun minLength(min: Int) = object : Validator<String> {
        override fun validate(input: String): ValidationResult {
            return if (input.length >= min) {
                ValidationResult(true)
            } else {
                ValidationResult(false, "Minimum length is $min")
            }
        }
    }

    val Required = object : Validator<String> {
        override fun validate(input: String): ValidationResult {
            return if (input.isNotBlank()) {
                ValidationResult(true)
            } else {
                ValidationResult(false, "Field is required")
            }
        }
    }
}
