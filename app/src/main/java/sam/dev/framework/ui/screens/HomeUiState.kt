package sam.dev.framework.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import sam.dev.framework.ui.theme.AppThemeType
import sam.dev.framework.ui.theme.ThemeMode
import sam.dev.framework.ui.theme.ContrastLevel
import sam.dev.framework.ui.theme.AppWidgetConfig

class HomeUiState(
    name: String = "",
    email: String = "",
    password: String = "",
    receiveNotification: Boolean = false,
    selectedCountry: String = "India",
    themeType: AppThemeType = AppThemeType.DEFAULT,
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    contrastLevel: ContrastLevel = ContrastLevel.STANDARD,
    widgetConfig: AppWidgetConfig = AppWidgetConfig()
) {
    var name by mutableStateOf(name)
    var email by mutableStateOf(email)
    var password by mutableStateOf(password)
    var receiveNotification by mutableStateOf(receiveNotification)
    var selectedCountry by mutableStateOf(selectedCountry)
    var themeType by mutableStateOf(themeType)
    var themeMode by mutableStateOf(themeMode)
    var contrastLevel by mutableStateOf(contrastLevel)
    var widgetConfig by mutableStateOf(widgetConfig)
}
