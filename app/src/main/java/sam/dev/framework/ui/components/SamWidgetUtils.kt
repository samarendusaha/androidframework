package sam.dev.framework.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import sam.dev.framework.ui.theme.WidgetDesignSettings
import java.io.File

@Composable
fun getSamFontFamily(settings: WidgetDesignSettings): FontFamily {
    return if (settings.fontFilePath != null) {
        val fontFile = File(settings.fontFilePath)
        if (fontFile.exists()) FontFamily(Font(fontFile)) else FontFamily.Default
    } else {
        when (settings.fontFamilyName) {
            "SansSerif" -> FontFamily.SansSerif
            "Serif" -> FontFamily.Serif
            "Monospace" -> FontFamily.Monospace
            "Cursive" -> FontFamily.Cursive
            else -> FontFamily.Default
        }
    }
}

@Composable
fun getSamTextStyle(settings: WidgetDesignSettings, baseColor: Color): TextStyle {
    return TextStyle(
        fontSize = settings.fontSize,
        fontWeight = FontWeight(settings.fontWeight),
        letterSpacing = settings.letterSpacing.sp,
        fontFamily = getSamFontFamily(settings),
        color = baseColor.copy(alpha = settings.contentColorAlpha)
    )
}
