package sam.dev.framework.ui.components.checkbox

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import sam.dev.framework.ui.theme.LocalAppWidgetConfig

@Composable
fun SamCheckbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val settings = LocalAppWidgetConfig.current.checkboxSettings
    Checkbox(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        enabled = enabled,
        colors = CheckboxDefaults.colors(
            checkedColor = MaterialTheme.colorScheme.primary.copy(alpha = settings.containerColorAlpha),
            checkmarkColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = settings.contentColorAlpha)
        )
    )
}
