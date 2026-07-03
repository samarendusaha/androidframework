package sam.dev.framework.ui.components.buttons

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import sam.dev.framework.ui.components.text.SamTextField
import sam.dev.framework.ui.theme.basic.FrameworkTheme

@Preview(showBackground = true)
@Composable
private fun SamTextFieldPreview() {
    FrameworkTheme {
        SamTextField(
            value = "",
            onValueChange = {},
            label = "Name",
            placeholder = "Enter your name"
        )
    }
}
