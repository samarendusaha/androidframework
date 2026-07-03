package sam.dev.framework.ui.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import sam.dev.framework.ui.components.getSamTextStyle
import sam.dev.framework.ui.theme.LocalAppWidgetConfig

@Composable
fun SamButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    val settings = LocalAppWidgetConfig.current.buttonSettings
    val shape = RoundedCornerShape(settings.cornerRadius)
    val border = if (settings.borderWidth > 0.dp) BorderStroke(settings.borderWidth, MaterialTheme.colorScheme.outline) else null

    Button(
        onClick = onClick,
        modifier = modifier
            .shadow(settings.elevation, shape),
        enabled = enabled,
        shape = shape,
        border = border,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = settings.containerColorAlpha),
            contentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = settings.contentColorAlpha)
        ),
        content = {
            ProvideTextStyle(getSamTextStyle(settings, MaterialTheme.colorScheme.onPrimary)) {
                content()
            }
        }
    )
}
