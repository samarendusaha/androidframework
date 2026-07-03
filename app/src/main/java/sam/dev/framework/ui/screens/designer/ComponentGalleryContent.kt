package sam.dev.framework.ui.screens.designer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import sam.dev.framework.ui.components.*
import sam.dev.framework.ui.components.buttons.SamButton
import sam.dev.framework.ui.components.card.SamCard
import sam.dev.framework.ui.components.checkbox.SamCheckbox
import sam.dev.framework.ui.components.filterchip.SamFilterChip
import sam.dev.framework.ui.components.pswitch.SamSwitch
import sam.dev.framework.ui.components.text.SamTextField
import sam.dev.framework.ui.screens.HomeUiState
import sam.dev.framework.ui.theme.LocalAppWidgetConfig

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ComponentGalleryContent(state: HomeUiState) {
    val widgetConfig = LocalAppWidgetConfig.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Text(
            text = "Framework Gallery",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        // --- Buttons Section ---
        GallerySection(title = "Buttons") {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SamButton(onClick = { }) { Text("Primary") }
                
                // Elevated button not yet in SamWidgets, keeping it or adding it?
                // For now just showing how SamButton is used.
                ElevatedButton(
                    onClick = { },
                    shape = RoundedCornerShape(widgetConfig.buttonSettings.cornerRadius),
                    elevation = ButtonDefaults.elevatedButtonElevation(widgetConfig.buttonSettings.elevation)
                ) { Text("Elevated", style = getSamTextStyle(widgetConfig.buttonSettings, LocalContentColor.current)) }
            }
        }

        // --- Cards Section ---
        GallerySection(title = "Cards") {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                SamCard(modifier = Modifier.size(width = 160.dp, height = 100.dp)) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Framework Card")
                    }
                }
            }
        }

        // --- Inputs Section ---
        GallerySection(title = "TextFields") {
            SamTextField(
                value = "Sample Text",
                onValueChange = {},
                modifier = Modifier.fillMaxWidth()
            )
        }

        // --- Selection Controls ---
        GallerySection(title = "Selection Controls") {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Switch", style = MaterialTheme.typography.labelSmall)
                    SamSwitch(checked = true, onCheckedChange = {})
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Checkbox", style = MaterialTheme.typography.labelSmall)
                    SamCheckbox(checked = true, onCheckedChange = {})
                }
            }
        }

        // --- Chips Section ---
        GallerySection(title = "Chips") {
            val assistSettings = widgetConfig.assistChipSettings
            
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SamFilterChip(
                    selected = true,
                    onClick = {},
                    label = { Text("Filter") }
                )
                AssistChip(
                    onClick = {},
                    label = { Text("Assist", style = getSamTextStyle(assistSettings, LocalContentColor.current)) },
                    shape = RoundedCornerShape(assistSettings.cornerRadius),
                    leadingIcon = { Icon(Icons.Default.Info, null, modifier = Modifier.size(18.dp)) }
                )
            }
        }

        // --- FAB & Segmented ---
        GallerySection(title = "Actions") {
            val fabSettings = widgetConfig.fabSettings
            val segSettings = widgetConfig.segmentedButtonSettings
            
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                FloatingActionButton(
                    onClick = {},
                    shape = RoundedCornerShape(fabSettings.cornerRadius),
                    elevation = FloatingActionButtonDefaults.elevation(fabSettings.elevation)
                ) { Icon(Icons.Default.Add, null) }
                
                SingleChoiceSegmentedButtonRow {
                    SegmentedButton(
                        selected = true,
                        onClick = {},
                        shape = SegmentedButtonDefaults.itemShape(0, 2, RoundedCornerShape(segSettings.cornerRadius))
                    ) { Text("Option 1") }
                    SegmentedButton(
                        selected = false,
                        onClick = {},
                        shape = SegmentedButtonDefaults.itemShape(1, 2, RoundedCornerShape(segSettings.cornerRadius))
                    ) { Text("Option 2") }
                }
            }
        }

        // --- Sliders & Progress ---
        GallerySection(title = "Indicators") {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Slider(value = 0.6f, onValueChange = {})
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator()
                    LinearProgressIndicator(modifier = Modifier.weight(1f))
                }
            }
        }

        Spacer(modifier = Modifier.height(64.dp))
    }
}

@Composable
private fun GallerySection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
        content()
    }
}
