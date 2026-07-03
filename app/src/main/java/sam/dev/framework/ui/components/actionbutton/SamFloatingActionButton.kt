package sam.dev.framework.ui.components.actionbutton

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import sam.dev.framework.ui.theme.LocalAppWidgetConfig

@Composable
fun SamFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val settings = LocalAppWidgetConfig.current.fabSettings
    val shape = RoundedCornerShape(settings.cornerRadius)
    
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        shape = shape,
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        elevation = FloatingActionButtonDefaults.elevation(settings.elevation),
        content = content
    )
}
