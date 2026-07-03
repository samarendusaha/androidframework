package sam.dev.framework.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import org.json.JSONObject

@Immutable
data class AppWidgetConfig(
    val buttonSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 100.dp, elevation = 2.dp, fontSize = 14.sp),
    val cardSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 16.dp, elevation = 1.dp, fontSize = 16.sp),
    val chipSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 8.dp, fontSize = 14.sp),
    val textFieldSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 12.dp, fontSize = 16.sp),
    val switchSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 100.dp),
    val checkboxSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 2.dp),
    val fabSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 16.dp, elevation = 6.dp),
    val segmentedButtonSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 100.dp, fontSize = 14.sp),
    val assistChipSettings: WidgetDesignSettings = WidgetDesignSettings(cornerRadius = 8.dp, fontSize = 14.sp),
    val sliderSettings: WidgetDesignSettings = WidgetDesignSettings(),
    val progressSettings: WidgetDesignSettings = WidgetDesignSettings()
) {
    fun toJson(): String {
        val root = JSONObject()
        
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.BUTTON)) 
            root.put("button", buttonSettings.toJSONObject(DesignerWidgetType.BUTTON))
        
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.CARD)) 
            root.put("card", cardSettings.toJSONObject(DesignerWidgetType.CARD))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.CHIP)) 
            root.put("chip", chipSettings.toJSONObject(DesignerWidgetType.CHIP))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.TEXT_FIELD)) 
            root.put("textField", textFieldSettings.toJSONObject(DesignerWidgetType.TEXT_FIELD))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.SWITCH)) 
            root.put("switch", switchSettings.toJSONObject(DesignerWidgetType.SWITCH))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.CHECKBOX)) 
            root.put("checkbox", checkboxSettings.toJSONObject(DesignerWidgetType.CHECKBOX))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.FAB)) 
            root.put("fab", fabSettings.toJSONObject(DesignerWidgetType.FAB))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.SEGMENTED_BUTTON)) 
            root.put("segmentedButton", segmentedButtonSettings.toJSONObject(DesignerWidgetType.SEGMENTED_BUTTON))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.ASSIST_CHIP)) 
            root.put("assistChip", assistChipSettings.toJSONObject(DesignerWidgetType.ASSIST_CHIP))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.SLIDER)) 
            root.put("slider", sliderSettings.toJSONObject(DesignerWidgetType.SLIDER))
            
        if (DesignerControlConfig.isWidgetVisible(DesignerWidgetType.PROGRESS)) 
            root.put("progress", progressSettings.toJSONObject(DesignerWidgetType.PROGRESS))
            
        return root.toString(2)
    }

    companion object {
        fun fromJson(jsonStr: String): AppWidgetConfig {
            return try {
                val json = JSONObject(jsonStr)
                AppWidgetConfig(
                    buttonSettings = WidgetDesignSettings.fromJson(json.optJSONObject("button") ?: JSONObject()),
                    cardSettings = WidgetDesignSettings.fromJson(json.optJSONObject("card") ?: JSONObject()),
                    chipSettings = WidgetDesignSettings.fromJson(json.optJSONObject("chip") ?: JSONObject()),
                    textFieldSettings = WidgetDesignSettings.fromJson(json.optJSONObject("textField") ?: JSONObject()),
                    switchSettings = WidgetDesignSettings.fromJson(json.optJSONObject("switch") ?: JSONObject()),
                    checkboxSettings = WidgetDesignSettings.fromJson(json.optJSONObject("checkbox") ?: JSONObject()),
                    fabSettings = WidgetDesignSettings.fromJson(json.optJSONObject("fab") ?: JSONObject()),
                    segmentedButtonSettings = WidgetDesignSettings.fromJson(json.optJSONObject("segmentedButton") ?: JSONObject()),
                    assistChipSettings = WidgetDesignSettings.fromJson(json.optJSONObject("assistChip") ?: JSONObject()),
                    sliderSettings = WidgetDesignSettings.fromJson(json.optJSONObject("slider") ?: JSONObject()),
                    progressSettings = WidgetDesignSettings.fromJson(json.optJSONObject("progress") ?: JSONObject())
                )
            } catch (e: Exception) {
                AppWidgetConfig() // Fallback to default
            }
        }
    }
}

@Immutable
data class WidgetDesignSettings(
    val cornerRadius: Dp = 12.dp,
    val borderWidth: Dp = 1.dp,
    val elevation: Dp = 0.dp,
    val horizontalPadding: Dp = 0.dp,
    val verticalPadding: Dp = 0.dp,
    val containerColorAlpha: Float = 1.0f,
    val contentColorAlpha: Float = 1.0f,
    val fontSize: TextUnit = 14.sp,
    val fontWeight: Int = 400, // 100-900
    val letterSpacing: Float = 0f,
    val fontFamilyName: String = "Default",
    val fontFilePath: String? = null
) {
    fun toJSONObject(type: DesignerWidgetType): JSONObject {
        val json = JSONObject()
        
        if (DesignerControlConfig.isPropertyVisible(type, DesignerControlConfig.Property.CORNER_RADIUS))
            json.put("cornerRadius", cornerRadius.value)
            
        if (DesignerControlConfig.isPropertyVisible(type, DesignerControlConfig.Property.BORDER_WIDTH))
            json.put("borderWidth", borderWidth.value)
            
        if (DesignerControlConfig.isPropertyVisible(type, DesignerControlConfig.Property.ELEVATION))
            json.put("elevation", elevation.value)
            
        if (DesignerControlConfig.isPropertyVisible(type, DesignerControlConfig.Property.PADDING)) {
            json.put("hPadding", horizontalPadding.value)
            json.put("vPadding", verticalPadding.value)
        }
            
        if (DesignerControlConfig.isPropertyVisible(type, DesignerControlConfig.Property.OPACITY)) {
            json.put("containerAlpha", containerColorAlpha)
            json.put("contentAlpha", contentColorAlpha)
        }
            
        if (DesignerControlConfig.isPropertyVisible(type, DesignerControlConfig.Property.TYPOGRAPHY)) {
            json.put("fontSize", fontSize.value)
            json.put("fontWeight", fontWeight)
            json.put("letterSpacing", letterSpacing)
        }
            
        if (DesignerControlConfig.isPropertyVisible(type, DesignerControlConfig.Property.FONT_FAMILY)) {
            json.put("fontFamily", fontFamilyName)
            json.put("fontPath", fontFilePath ?: JSONObject.NULL)
        }
        
        return json
    }

    // Keep the old toJson for compatibility if needed, or remove it
    fun toJson(): String = toJSONObject(DesignerWidgetType.BUTTON).toString()

    companion object {
        fun fromJson(json: JSONObject): WidgetDesignSettings {
            return WidgetDesignSettings(
                cornerRadius = (json.optDouble("cornerRadius", 12.0)).toFloat().dp,
                borderWidth = (json.optDouble("borderWidth", 1.0)).toFloat().dp,
                elevation = (json.optDouble("elevation", 0.0)).toFloat().dp,
                horizontalPadding = (json.optDouble("hPadding", 16.0)).toFloat().dp,
                verticalPadding = (json.optDouble("vPadding", 8.0)).toFloat().dp,
                containerColorAlpha = (json.optDouble("containerAlpha", 1.0)).toFloat(),
                contentColorAlpha = (json.optDouble("contentAlpha", 1.0)).toFloat(),
                fontSize = (json.optDouble("fontSize", 14.0)).toFloat().sp,
                fontWeight = json.optInt("fontWeight", 400),
                letterSpacing = (json.optDouble("letterSpacing", 0.0)).toFloat(),
                fontFamilyName = json.optString("fontFamily", "Default"),
                fontFilePath = if (json.isNull("fontPath")) null else json.getString("fontPath")
            )
        }
    }
}

val LocalAppWidgetConfig = staticCompositionLocalOf { AppWidgetConfig() }
