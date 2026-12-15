package es.enzo.tinderfeo.navigation

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme
import es.enzo.tinderfeo.presentation.screen.AboutScreen

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {

    val backStack =
        rememberNavBackStack(AboutScreenKey, QuoteListScreenKey, QuoteDetailsScreenKey(1))

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryProvider = entryProvider {

            entry<AboutScreenKey> {
                AboutScreen(
                    onBack = { backStack.removeLastOrNull() }
                )
            }

        }
    )
}

@Preview
@Composable
private fun NavigationRootPreview() {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            NavigationRoot()
        }
    }
}