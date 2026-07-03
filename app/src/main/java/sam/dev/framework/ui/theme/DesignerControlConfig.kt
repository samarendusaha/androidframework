package sam.dev.framework.ui.theme

/**
 * Configuration for the Framework Designer UI.
 * Use this file to control which widgets and properties are exposed in the designer.
 */

enum class DesignerWidgetType {
    BUTTON, CARD, CHIP, TEXT_FIELD, SWITCH, CHECKBOX, FAB, SEGMENTED_BUTTON, ASSIST_CHIP, SLIDER, PROGRESS
}

object DesignerControlConfig {

    enum class Property {
        CORNER_RADIUS,
        BORDER_WIDTH,
        ELEVATION,
        PADDING,
        OPACITY,
        TYPOGRAPHY,
        FONT_FAMILY
    }
    
    // Define which widgets appear in the Designer's Tab Row and the generated code
    val visibleWidgets = listOf(
        DesignerWidgetType.BUTTON,
        DesignerWidgetType.CARD,
        //DesignerWidgetType.CHIP,
        //DesignerWidgetType.TEXT_FIELD,
        //DesignerWidgetType.SWITCH,
        //DesignerWidgetType.CHECKBOX,
        //DesignerWidgetType.FAB,
        //DesignerWidgetType.SEGMENTED_BUTTON,
        //DesignerWidgetType.ASSIST_CHIP,
        //DesignerWidgetType.SLIDER,
        //DesignerWidgetType.PROGRESS
    )

    // Define which property sliders are visible for each widget
    // If a widget is not in this map, NO properties will be visible by default.
    private val widgetPropertyConfig: Map<DesignerWidgetType, Set<Property>> = mapOf(
        DesignerWidgetType.BUTTON to Property.values().toSet(),
        DesignerWidgetType.CARD to setOf(
            Property.CORNER_RADIUS,
            Property.ELEVATION,
            Property.PADDING,
            Property.OPACITY
        ),
        DesignerWidgetType.CHIP to setOf(
            Property.CORNER_RADIUS,
            Property.ELEVATION,
            Property.PADDING,
            Property.OPACITY
        ),
        DesignerWidgetType.TEXT_FIELD to setOf(
            Property.CORNER_RADIUS,
            Property.ELEVATION,
            Property.PADDING,
            Property.OPACITY
        ),
    )


// Sample code
//    private val excludedButtonProperties = setOf(
//        Property.CORNER_RADIUS,
//        Property.ELEVATION,
//        Property.PADDING,
//        Property.OPACITY
//    )
//
//    private val widgetPropertyConfig: Map<DesignerWidgetType, Set<Property>> = mapOf(
//        DesignerWidgetType.BUTTON to Property.values().toSet().minus(excludedButtonProperties),
//        DesignerWidgetType.CARD to setOf(Property.CORNER_RADIUS)
//    )


    /**
     * Checks if a specific property should be visible for the given widget type.
     */
    fun isPropertyVisible(widget: DesignerWidgetType, property: Property): Boolean {
        return widgetPropertyConfig[widget]?.contains(property) ?: false
    }

    /**
     * Checks if a widget should be included in the designer and generated code.
     */
    fun isWidgetVisible(widget: DesignerWidgetType): Boolean {
        return visibleWidgets.contains(widget)
    }
}
