package sam.dev.framework.ui.screens.designer

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import sam.dev.framework.ui.theme.AppThemeType
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.ui.graphics.Color
import sam.dev.framework.ui.screens.HomeUiState
import sam.dev.framework.ui.theme.ContrastLevel
import sam.dev.framework.ui.theme.ThemeMode

@Composable
fun SettingsContent(state: HomeUiState) {
    var expandedSection by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "App Settings",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // General Settings Section
        ExpandableSection(
            title = "General",
            icon = Icons.Default.Settings,
            isExpanded = expandedSection == "general",
            onExpandClick = {
                expandedSection = if (expandedSection == "general") null else "general"
            }
        ) {
            Column {
                ListItem(
                    headlineContent = { Text("Notifications") },
                    supportingContent = { Text("Daily updates and alerts") },
                    leadingContent = { Icon(Icons.Default.Notifications, contentDescription = null) },
                    trailingContent = {
                        Switch(
                            checked = state.receiveNotification,
                            onCheckedChange = { state.receiveNotification = it }
                        )
                    }
                )
                ListItem(
                    headlineContent = { Text("Region") },
                    supportingContent = { Text(state.selectedCountry) },
                    leadingContent = { Icon(Icons.Default.Public, contentDescription = null) },
                    modifier = Modifier.clickable { /* TODO: Change Country */ }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Appearance Section (Theme Mode & Contrast)
        ExpandableSection(
            title = "Appearance",
            icon = Icons.Default.DarkMode,
            isExpanded = expandedSection == "appearance",
            onExpandClick = {
                expandedSection = if (expandedSection == "appearance") null else "appearance"
            }
        ) {
            Column {
                Text(
                    text = "Theme Mode",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                ThemeMode.entries.forEach { mode ->
                    ListItem(
                        headlineContent = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) },
                        leadingContent = {
                            val icon = when (mode) {
                                ThemeMode.SYSTEM -> Icons.Default.Settings
                                ThemeMode.LIGHT -> Icons.Default.LightMode
                                ThemeMode.DARK -> Icons.Default.DarkMode
                            }
                            Icon(icon, contentDescription = null)
                        },
                        trailingContent = {
                            RadioButton(
                                selected = state.themeMode == mode,
                                onClick = { state.themeMode = mode }
                            )
                        },
                        modifier = Modifier.clickable { state.themeMode = mode }
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))

                Text(
                    text = "Contrast Level",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                ContrastLevel.entries.forEach { level ->
                    ListItem(
                        headlineContent = { Text(level.name.lowercase().replaceFirstChar { it.uppercase() }) },
                        leadingContent = { Icon(Icons.Default.Contrast, contentDescription = null) },
                        trailingContent = {
                            RadioButton(
                                selected = state.contrastLevel == level,
                                onClick = { state.contrastLevel = level }
                            )
                        },
                        modifier = Modifier.clickable { state.contrastLevel = level }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Accent Color Section
        ExpandableSection(
            title = "Personalization",
            icon = Icons.Default.Palette,
            isExpanded = expandedSection == "personalization",
            onExpandClick = {
                expandedSection = if (expandedSection == "personalization") null else "personalization"
            }
        ) {
            Column {
                AppThemeType.entries.forEach { theme ->
                    ListItem(
                        headlineContent = { Text(theme.name.lowercase().replaceFirstChar { it.uppercase() }) },
                        leadingContent = {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(getThemePreviewColor(theme))
                            )
                        },
                        trailingContent = {
                            RadioButton(
                                selected = state.themeType == theme,
                                onClick = { state.themeType = theme }
                            )
                        },
                        modifier = Modifier.clickable { state.themeType = theme }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // About Section
        ExpandableSection(
            title = "About",
            icon = Icons.Default.Info,
            isExpanded = expandedSection == "about",
            onExpandClick = {
                expandedSection = if (expandedSection == "about") null else "about"
            }
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Material 3 Demo App",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Version 1.0.0 (Build 2024)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "A showcase of modern Android UI components using Jetpack Compose and Material Design 3.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun ExpandableSection(
    title: String,
    icon: ImageVector,
    isExpanded: Boolean,
    onExpandClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isExpanded) 
                MaterialTheme.colorScheme.surfaceContainerHigh 
            else 
                MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = MaterialTheme.shapes.large
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onExpandClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = if (isExpanded) FontWeight.Bold else FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (isExpanded) "Collapse" else "Expand"
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                    content()
                }
            }
        }
    }
}

@Composable
private fun getThemePreviewColor(theme: AppThemeType): Color {
    return when (theme) {
        AppThemeType.DEFAULT -> Color(0xFF00639B)
        AppThemeType.BLUE -> Color(0xFF555992)
        AppThemeType.RED -> Color(0xFF904B40)
        AppThemeType.PINK -> Color(0xFF8D4959)
        AppThemeType.GREEN -> Color(0xFF4C662B)
        AppThemeType.YELLOW -> Color(0xFF616118)
        AppThemeType.PURPLE -> Color(0xFF804D7A)
        AppThemeType.ORANGE -> Color(0xFF815512)
    }
}
