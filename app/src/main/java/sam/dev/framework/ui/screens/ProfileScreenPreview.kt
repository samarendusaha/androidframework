package sam.dev.framework.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import sam.dev.framework.ui.theme.basic.FrameworkTheme

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun ProfileScreenPreview() {
    FrameworkTheme {
        ProfileContent(PreviewData.homeState)
    }
}
