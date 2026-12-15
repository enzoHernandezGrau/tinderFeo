package es.enzo.tinderfeo.navigation

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import es.enzo.tinderfeo.data.QuoteManager
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme
import es.enzo.tinderfeo.presentation.screen.AboutScreen
import es.enzo.tinderfeo.presentation.screen.QuoteDetailsScreen
import es.enzo.tinderfeo.presentation.screen.quote_list.QuoteListScreen

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {

    val backStack =
        rememberNavBackStack(
            QuoteListScreenKey
        )

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryProvider = entryProvider {

            entry<AboutScreenKey> {
                AboutScreen(
                    onBack = { backStack.removeLastOrNull() }
                )
            }

            entry<QuoteListScreenKey> {
                QuoteListScreen(
                    quotes = QuoteManager.quotes,
                    onAbout = { backStack += AboutScreenKey },
                    onQuoteSelection = {backStack+= QuoteDetailsScreenKey(it.id)},
                    onFavourite = { QuoteManager.toggleFavourite(it.id)}
                )
            }

            entry<QuoteDetailsScreenKey> {
                QuoteDetailsScreen(
                    quote = QuoteManager.getQuoteById(it.QuoteId)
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