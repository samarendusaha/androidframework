package sam.dev.framework.ui.components.pswitch

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import sam.dev.framework.ui.theme.LocalAppWidgetConfig

@Composable
fun SamSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val settings = LocalAppWidgetConfig.current.switchSettings
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        enabled = enabled,
        colors = SwitchDefaults.colors(
            checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = settings.containerColorAlpha),
            checkedThumbColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = settings.contentColorAlpha)
        )
    )
}
