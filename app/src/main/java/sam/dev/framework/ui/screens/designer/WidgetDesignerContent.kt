package sam.dev.framework.ui.screens.designer

import android.graphics.fonts.SystemFonts
import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.ClipEntry
import android.content.ClipData
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject
import sam.dev.framework.ui.screens.HomeUiState
import sam.dev.framework.ui.theme.WidgetDesignSettings
import sam.dev.framework.ui.theme.AppWidgetConfig
import sam.dev.framework.ui.theme.DesignerControlConfig
import sam.dev.framework.ui.theme.DesignerControlConfig.Property
import java.io.File

import sam.dev.framework.ui.theme.DesignerWidgetType

data class SystemFontInfo(val name: String, val file: File) {
    val fontFamily: FontFamily by lazy { FontFamily(Font(file)) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WidgetDesignerContent(state: HomeUiState) {
    var selectedWidget by remember { mutableStateOf(DesignerControlConfig.visibleWidgets.firstOrNull() ?: DesignerWidgetType.BUTTON) }
    var widgetText by remember { mutableStateOf("Framework Widget") }
    var showImportDialog by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val systemFonts = remember {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            SystemFonts.getAvailableFonts()
                .filter { it.file != null }
                .map { SystemFontInfo(it.file!!.nameWithoutExtension, it.file!!) }
                .distinctBy { it.name }
                .sortedBy { it.name }
        } else {
            val fontDir = File("/system/fonts")
            val files = fontDir.listFiles() ?: emptyArray()
            files.filter { it.extension == "ttf" || it.extension == "otf" }
                .map { SystemFontInfo(it.nameWithoutExtension, it) }
                .sortedBy { it.name }
        }
    }

    // Using global state directly for reactivity across app
    val currentConfig = state.widgetConfig
    val selectedSettings = when(selectedWidget) {
        DesignerWidgetType.BUTTON -> currentConfig.buttonSettings
        DesignerWidgetType.CARD -> currentConfig.cardSettings
        DesignerWidgetType.CHIP -> currentConfig.chipSettings
        DesignerWidgetType.TEXT_FIELD -> currentConfig.textFieldSettings
        DesignerWidgetType.SWITCH -> currentConfig.switchSettings
        DesignerWidgetType.CHECKBOX -> currentConfig.checkboxSettings
        DesignerWidgetType.FAB -> currentConfig.fabSettings
        DesignerWidgetType.SEGMENTED_BUTTON -> currentConfig.segmentedButtonSettings
        DesignerWidgetType.ASSIST_CHIP -> currentConfig.assistChipSettings
        DesignerWidgetType.SLIDER -> currentConfig.sliderSettings
        DesignerWidgetType.PROGRESS -> currentConfig.progressSettings
    }

    if (showImportDialog) {
        ImportConfigDialog(
            onDismiss = { showImportDialog = false },
            onImport = { json ->
                state.widgetConfig = AppWidgetConfig.fromJson(json)
                showImportDialog = false
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // --- FIXED TOP SECTION ---
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Framework Designer",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val clipboard = LocalClipboard.current
                    IconButton(
                        onClick = { showImportDialog = true },
                    ) {
                        Icon(Icons.Default.FileDownload, contentDescription = "Import JSON")
                    }
                    IconButton(
                        onClick = {
                            val clipEntry = ClipEntry(
                                ClipData.newPlainText("widget_config", state.widgetConfig.toJson())
                            )
                            scope.launch {
                                clipboard.setClipEntry(clipEntry)
                            }
                        },
                    ) {
                        Icon(Icons.Default.FileUpload, contentDescription = "Export JSON")
                    }
                }
            }

            // --- WIDGET SELECTOR ---
            PrimaryScrollableTabRow(
                selectedTabIndex = DesignerControlConfig.visibleWidgets.indexOf(selectedWidget).coerceAtLeast(0),
                edgePadding = 0.dp,
                containerColor = Color.Transparent,
                divider = {}
            ) {
                DesignerControlConfig.visibleWidgets.forEach { type ->
                    Tab(
                        selected = selectedWidget == type,
                        onClick = { selectedWidget = type },
                        text = { Text(type.name.replace("_", " ").lowercase().replaceFirstChar { it.uppercase() }) }
                    )
                }
            }

            // --- PREVIEW AREA ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                shape = MaterialTheme.shapes.large
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    val shape = RoundedCornerShape(selectedSettings.cornerRadius)
                    val border = if (selectedSettings.borderWidth > 0.dp) BorderStroke(selectedSettings.borderWidth, MaterialTheme.colorScheme.outline) else null
                    
                    val fontFamily = if (selectedSettings.fontFilePath != null) {
                        val fontFile = File(selectedSettings.fontFilePath)
                        if (fontFile.exists()) FontFamily(Font(fontFile)) else FontFamily.Default
                    } else {
                        when(selectedSettings.fontFamilyName) {
                            "SansSerif" -> FontFamily.SansSerif
                            "Serif" -> FontFamily.Serif
                            "Monospace" -> FontFamily.Monospace
                            "Cursive" -> FontFamily.Cursive
                            else -> FontFamily.Default
                        }
                    }
                    val textStyle = TextStyle(
                        fontSize = selectedSettings.fontSize,
                        fontWeight = FontWeight(selectedSettings.fontWeight),
                        letterSpacing = selectedSettings.letterSpacing.sp,
                        fontFamily = fontFamily,
                        color = LocalContentColor.current.copy(alpha = selectedSettings.contentColorAlpha)
                    )

                    when (selectedWidget) {
                        DesignerWidgetType.BUTTON -> {
                            Button(
                                onClick = { },
                                modifier = Modifier
                                    .shadow(selectedSettings.elevation, shape)
                                    .padding(
                                        horizontal = selectedSettings.horizontalPadding,
                                        vertical = selectedSettings.verticalPadding
                                    ),
                                shape = shape,
                                border = border,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = selectedSettings.containerColorAlpha),
                                    contentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = selectedSettings.contentColorAlpha)
                                )
                            ) { 
                                Text(
                                    text = widgetText,
                                    style = textStyle
                                ) 
                            }
                        }
                        DesignerWidgetType.CARD -> {
                            Card(
                                modifier = Modifier
                                    .size(width = 200.dp, height = 120.dp)
                                    .shadow(selectedSettings.elevation, shape),
                                shape = shape,
                                border = border,
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = selectedSettings.containerColorAlpha),
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = selectedSettings.contentColorAlpha)
                                )
                            ) {
                                Box(
                                    Modifier
                                        .fillMaxSize()
                                        .padding(
                                            horizontal = selectedSettings.horizontalPadding,
                                            vertical = selectedSettings.verticalPadding
                                        ),
                                    contentAlignment = Alignment.Center
                                ) { 
                                    Text(
                                        text = widgetText,
                                        style = textStyle
                                    ) 
                                }
                            }
                        }
                        DesignerWidgetType.CHIP -> {
                            FilterChip(
                                selected = true,
                                onClick = {},
                                label = { 
                                    Text(
                                        text = widgetText,
                                        style = textStyle,
                                        modifier = Modifier.padding(horizontal = selectedSettings.horizontalPadding, vertical = selectedSettings.verticalPadding)
                                    ) 
                                },
                                shape = shape,
                                border = border?.let { 
                                    FilterChipDefaults.filterChipBorder(
                                        enabled = true, 
                                        selected = true, 
                                        borderColor = MaterialTheme.colorScheme.outline.copy(alpha = selectedSettings.contentColorAlpha), 
                                        borderWidth = selectedSettings.borderWidth
                                    ) 
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = selectedSettings.containerColorAlpha),
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = selectedSettings.contentColorAlpha)
                                )
                            )
                        }
                        DesignerWidgetType.TEXT_FIELD -> {
                            OutlinedTextField(
                                value = widgetText,
                                onValueChange = { widgetText = it },
                                shape = shape,
                                textStyle = textStyle,
                                modifier = Modifier
                                    .padding(horizontal = 16.dp)
                                    .fillMaxWidth()
                            )
                        }
                        DesignerWidgetType.SWITCH -> {
                            var checked by remember { mutableStateOf(true) }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text("Switch Label")
                                Switch(
                                    checked = checked,
                                    onCheckedChange = { checked = it }
                                )
                            }
                        }
                        DesignerWidgetType.CHECKBOX -> {
                            var checked by remember { mutableStateOf(true) }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Checkbox(
                                    checked = checked,
                                    onCheckedChange = { checked = it }
                                )
                                Text("Checkbox Label")
                            }
                        }
                        DesignerWidgetType.FAB -> {
                            FloatingActionButton(
                                onClick = { },
                                shape = shape,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                elevation = FloatingActionButtonDefaults.elevation(selectedSettings.elevation)
                            ) {
                                Icon(Icons.Default.FileUpload, contentDescription = "Add")
                            }
                        }
                        DesignerWidgetType.SEGMENTED_BUTTON -> {
                            var selectedIndex by remember { mutableStateOf(0) }
                            val options = listOf("Day", "Month", "Year")
                            SingleChoiceSegmentedButtonRow {
                                options.forEachIndexed { index, label ->
                                    SegmentedButton(
                                        shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size, baseShape = shape),
                                        onClick = { selectedIndex = index },
                                        selected = index == selectedIndex
                                    ) {
                                        Text(label)
                                    }
                                }
                            }
                        }
                        DesignerWidgetType.ASSIST_CHIP -> {
                            AssistChip(
                                onClick = { },
                                label = { Text(widgetText) },
                                shape = shape,
                                leadingIcon = {
                                    Icon(
                                        Icons.Default.FileDownload,
                                        contentDescription = null,
                                        modifier = Modifier.size(AssistChipDefaults.IconSize)
                                    )
                                }
                            )
                        }
                        DesignerWidgetType.SLIDER -> {
                            var sliderValue by remember { mutableStateOf(0.5f) }
                            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                                Text("Slider Value: ${(sliderValue * 100).toInt()}%")
                                Slider(
                                    value = sliderValue,
                                    onValueChange = { sliderValue = it }
                                )
                            }
                        }
                        DesignerWidgetType.PROGRESS -> {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(16.dp),
                                modifier = Modifier.padding(16.dp)
                            ) {
                                CircularProgressIndicator()
                                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                            }
                        }
                    }
                }
            }
        }

        // --- CONTROLS AREA (Scrollable) ---
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (DesignerControlConfig.isPropertyVisible(selectedWidget, Property.CORNER_RADIUS)) {
                DesignerSlider(
                    label = "Corner Radius: ${selectedSettings.cornerRadius.value.toInt()}dp",
                    value = selectedSettings.cornerRadius.value,
                    onValueChange = { newValue ->
                        updateGlobalConfig(state, selectedWidget, selectedSettings.copy(cornerRadius = newValue.dp))
                    },
                    valueRange = 0f..50f
                )
            }

            if (DesignerControlConfig.isPropertyVisible(selectedWidget, Property.BORDER_WIDTH)) {
                DesignerSlider(
                    label = "Border Width: ${selectedSettings.borderWidth.value.toInt()}dp",
                    value = selectedSettings.borderWidth.value,
                    onValueChange = { newValue ->
                        updateGlobalConfig(state, selectedWidget, selectedSettings.copy(borderWidth = newValue.dp))
                    },
                    valueRange = 0f..10f
                )
            }

            if (DesignerControlConfig.isPropertyVisible(selectedWidget, Property.ELEVATION)) {
                DesignerSlider(
                    label = "Elevation: ${selectedSettings.elevation.value.toInt()}dp",
                    value = selectedSettings.elevation.value,
                    onValueChange = { newValue ->
                        updateGlobalConfig(state, selectedWidget, selectedSettings.copy(elevation = newValue.dp))
                    },
                    valueRange = 0f..20f
                )
            }

            if (DesignerControlConfig.isPropertyVisible(selectedWidget, Property.PADDING)) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(Modifier.weight(1f)) {
                        DesignerSlider(
                            label = "H-Padding: ${selectedSettings.horizontalPadding.value.toInt()}dp",
                            value = selectedSettings.horizontalPadding.value,
                            onValueChange = { newValue ->
                                updateGlobalConfig(state, selectedWidget, selectedSettings.copy(horizontalPadding = newValue.dp))
                            },
                            valueRange = 0f..40f
                        )
                    }
                    Column(Modifier.weight(1f)) {
                        DesignerSlider(
                            label = "V-Padding: ${selectedSettings.verticalPadding.value.toInt()}dp",
                            value = selectedSettings.verticalPadding.value,
                            onValueChange = { newValue ->
                                updateGlobalConfig(state, selectedWidget, selectedSettings.copy(verticalPadding = newValue.dp))
                            },
                            valueRange = 0f..40f
                        )
                    }
                }
            }

            if (DesignerControlConfig.isPropertyVisible(selectedWidget, Property.OPACITY)) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(Modifier.weight(1f)) {
                        DesignerSlider(
                            label = "Container Opacity: ${(selectedSettings.containerColorAlpha * 100).toInt()}%",
                            value = selectedSettings.containerColorAlpha,
                            onValueChange = { newValue ->
                                updateGlobalConfig(state, selectedWidget, selectedSettings.copy(containerColorAlpha = newValue))
                            },
                            valueRange = 0f..1f
                        )
                    }
                    Column(Modifier.weight(1f)) {
                        DesignerSlider(
                            label = "Content Opacity: ${(selectedSettings.contentColorAlpha * 100).toInt()}%",
                            value = selectedSettings.contentColorAlpha,
                            onValueChange = { newValue ->
                                updateGlobalConfig(state, selectedWidget, selectedSettings.copy(contentColorAlpha = newValue))
                            },
                            valueRange = 0f..1f
                        )
                    }
                }
            }

            if (DesignerControlConfig.isPropertyVisible(selectedWidget, Property.TYPOGRAPHY)) {
                Text(text = "Typography", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                DesignerSlider(
                    label = "Font Size: ${selectedSettings.fontSize.value.toInt()}sp",
                    value = selectedSettings.fontSize.value,
                    onValueChange = { newValue ->
                        updateGlobalConfig(state, selectedWidget, selectedSettings.copy(fontSize = newValue.sp))
                    },
                    valueRange = 8f..40f
                )

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(Modifier.weight(1f)) {
                        DesignerSlider(
                            label = "Font Weight: ${selectedSettings.fontWeight}",
                            value = selectedSettings.fontWeight.toFloat(),
                            onValueChange = { newValue ->
                                updateGlobalConfig(state, selectedWidget, selectedSettings.copy(fontWeight = newValue.toInt()))
                            },
                            valueRange = 100f..900f
                        )
                    }
                    Column(Modifier.weight(1f)) {
                        DesignerSlider(
                            label = "Letter Spacing: ${"%.1f".format(selectedSettings.letterSpacing)}sp",
                            value = selectedSettings.letterSpacing,
                            onValueChange = { newValue ->
                                updateGlobalConfig(state, selectedWidget, selectedSettings.copy(letterSpacing = newValue))
                            },
                            valueRange = -2f..10f
                        )
                    }
                }
            }

            if (DesignerControlConfig.isPropertyVisible(selectedWidget, Property.FONT_FAMILY)) {
                Text(text = "System Font Selector", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                
                var fontExpanded by remember { mutableStateOf(false) }
                val currentFontName = selectedSettings.fontFamilyName
                
                ExposedDropdownMenuBox(
                    expanded = fontExpanded,
                    onExpandedChange = { fontExpanded = !fontExpanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = currentFontName,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Select Font Family") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = fontExpanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                    )
                    
                    ExposedDropdownMenu(
                        expanded = fontExpanded,
                        onDismissRequest = { fontExpanded = false }
                    ) {
                        // System standard families first
                        listOf("Default", "SansSerif", "Serif", "Monospace", "Cursive").forEach { name ->
                            DropdownMenuItem(
                                text = { Text(name, fontFamily = when(name) {
                                    "SansSerif" -> FontFamily.SansSerif
                                    "Serif" -> FontFamily.Serif
                                    "Monospace" -> FontFamily.Monospace
                                    "Cursive" -> FontFamily.Cursive
                                    else -> FontFamily.Default
                                }) },
                                onClick = {
                                    updateGlobalConfig(state, selectedWidget, selectedSettings.copy(fontFamilyName = name, fontFilePath = null))
                                    fontExpanded = false
                                }
                            )
                        }
                        
                        Divider()
                        
                        // All discovered system fonts
                        systemFonts.forEach { fontInfo ->
                            DropdownMenuItem(
                                text = { Text(fontInfo.name, fontFamily = fontInfo.fontFamily) },
                                onClick = {
                                    updateGlobalConfig(state, selectedWidget, selectedSettings.copy(
                                        fontFamilyName = fontInfo.name,
                                        fontFilePath = fontInfo.file.absolutePath
                                    ))
                                    fontExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            // --- GLOBAL CONFIG PREVIEW ---
            val generatedCode = """
            // Framework Configuration JSON
            ${state.widgetConfig.toJson()}
            """.trimIndent()

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Global Framework Configuration", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SelectionContainer {
                        Text(
                            text = generatedCode,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ImportConfigDialog(onDismiss: () -> Unit, onImport: (String) -> Unit) {
    var jsonText by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Import Framework Config") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = jsonText,
                    onValueChange = { 
                        jsonText = it 
                        isError = false
                    },
                    label = { Text("Paste JSON here") },
                    isError = isError,
                    supportingText = if (isError) {
                        { Text("Invalid JSON format or missing fields") }
                    } else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace)
                )
            }
        },
        confirmButton = {
            Button(onClick = { 
                try {
                    // Quick validation check
                    val json = JSONObject(jsonText)
                    val requiredKeys = listOf("button", "card", "chip", "textField")
                    if (requiredKeys.all { json.has(it) }) {
                        onImport(jsonText)
                    } else {
                        isError = true
                    }
                } catch (e: Exception) {
                    isError = true
                }
            }) {
                Text("Import")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

private fun updateGlobalConfig(state: HomeUiState, type: DesignerWidgetType, newSettings: WidgetDesignSettings) {
    val current = state.widgetConfig
    state.widgetConfig = when(type) {
        DesignerWidgetType.BUTTON -> current.copy(buttonSettings = newSettings)
        DesignerWidgetType.CARD -> current.copy(cardSettings = newSettings)
        DesignerWidgetType.CHIP -> current.copy(chipSettings = newSettings)
        DesignerWidgetType.TEXT_FIELD -> current.copy(textFieldSettings = newSettings)
        DesignerWidgetType.SWITCH -> current.copy(switchSettings = newSettings)
        DesignerWidgetType.CHECKBOX -> current.copy(checkboxSettings = newSettings)
        DesignerWidgetType.FAB -> current.copy(fabSettings = newSettings)
        DesignerWidgetType.SEGMENTED_BUTTON -> current.copy(segmentedButtonSettings = newSettings)
        DesignerWidgetType.ASSIST_CHIP -> current.copy(assistChipSettings = newSettings)
        DesignerWidgetType.SLIDER -> current.copy(sliderSettings = newSettings)
        DesignerWidgetType.PROGRESS -> current.copy(progressSettings = newSettings)
    }
}

@Composable
private fun DesignerSlider(label: String, value: Float, onValueChange: (Float) -> Unit, valueRange: ClosedFloatingPointRange<Float>) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelLarge)
        Slider(value = value, onValueChange = onValueChange, valueRange = valueRange, modifier = Modifier.padding(horizontal = 8.dp))
    }
}
