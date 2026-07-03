package sam.dev.framework.ui.components.filterchip

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import sam.dev.framework.ui.components.getSamTextStyle
import sam.dev.framework.ui.theme.LocalAppWidgetConfig

@Composable
fun SamFilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    val settings = LocalAppWidgetConfig.current.chipSettings
    val shape = RoundedCornerShape(settings.cornerRadius)
    val border = if (settings.borderWidth > 0.dp) {
        FilterChipDefaults.filterChipBorder(
            enabled = enabled,
            selected = selected,
            borderColor = MaterialTheme.colorScheme.outline.copy(alpha = settings.contentColorAlpha),
            borderWidth = settings.borderWidth
        )
    } else null

    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            ProvideTextStyle(getSamTextStyle(settings, LocalContentColor.current)) {
                Box(Modifier.padding(horizontal = settings.horizontalPadding, vertical = settings.verticalPadding)) {
                    label()
                }
            }
        },
        modifier = modifier,
        enabled = enabled,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        shape = shape,
        border = border,
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = settings.containerColorAlpha),
            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = settings.contentColorAlpha)
        )
    )
}
