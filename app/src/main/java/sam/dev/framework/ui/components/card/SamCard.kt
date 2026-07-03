package sam.dev.framework.ui.components.card

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import sam.dev.framework.ui.components.getSamTextStyle
import sam.dev.framework.ui.theme.LocalAppWidgetConfig

import androidx.compose.ui.tooling.preview.Preview
import sam.dev.framework.ui.theme.basic.FrameworkTheme

@Composable
fun SamCard(
    modifier: Modifier = Modifier,
    shape: Shape? = null,
    colors: CardColors? = null,
    elevation: CardElevation? = null,
    border: BorderStroke? = null,
    content: @Composable () -> Unit
) {
    val settings = LocalAppWidgetConfig.current.cardSettings
    val resolvedShape = shape ?: RoundedCornerShape(settings.cornerRadius)
    val resolvedBorder = border ?: if (settings.borderWidth > 0.dp) BorderStroke(settings.borderWidth, MaterialTheme.colorScheme.outline) else null
    val resolvedColors = colors ?: CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = settings.containerColorAlpha),
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = settings.contentColorAlpha)
    )

    Card(
        modifier = modifier.shadow(settings.elevation, resolvedShape),
        shape = resolvedShape,
        colors = resolvedColors,
        border = resolvedBorder
    ) {
        Box(modifier = Modifier.padding(horizontal = settings.horizontalPadding, vertical = settings.verticalPadding)) {
            ProvideTextStyle(getSamTextStyle(settings, MaterialTheme.colorScheme.onSurfaceVariant)) {
                content()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SamCardPreview() {
    FrameworkTheme {
        Box(Modifier.padding(16.dp)) {
            SamCard {
                Text("This is a SamCard Preview")
            }
        }
    }
}

