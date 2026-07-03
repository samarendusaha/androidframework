package sam.dev.framework.ui.screens.designer

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import sam.dev.framework.ui.screens.PreviewData
import sam.dev.framework.ui.theme.basic.FrameworkTheme

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun ComponentGalleryPreview() {
    FrameworkTheme {
        ComponentGalleryContent(PreviewData.homeState)
    }
}
