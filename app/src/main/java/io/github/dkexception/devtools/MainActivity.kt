package io.github.dkexception.devtools

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.github.dkexception.devtools.ui.theme.DevtoolsTheme
import io.github.dkexception.devtools.ui.tools.ToolsRoute

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevtoolsTheme {
                ToolsRoute()
            }
        }
    }
}
