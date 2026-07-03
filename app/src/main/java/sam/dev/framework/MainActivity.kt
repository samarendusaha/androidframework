package sam.dev.framework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import sam.dev.framework.ui.screens.HomeScreen
import sam.dev.framework.ui.screens.PreviewData
import sam.dev.framework.ui.theme.basic.FrameworkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            val state = PreviewData.homeState
            FrameworkTheme(
                themeMode = state.themeMode,
                themeType = state.themeType,
                contrastLevel = state.contrastLevel,
                widgetConfig = state.widgetConfig
            ) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    HomeScreen(state)
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FrameworkTheme {
        Greeting("Android")
    }
}