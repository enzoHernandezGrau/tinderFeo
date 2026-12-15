package es.enzo.tinderfeo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import es.enzo.tinderfeo.navigation.NavigationRoot
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TinderFeoTheme {
                NavigationRoot()
            }
        }
    }
}
