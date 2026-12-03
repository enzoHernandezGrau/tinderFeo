package es.enzo.tinderfeo.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import es.enzo.tinderfeo.data.QuoteProvider
import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.components.TopAppBarWithBackNavigationButton
import es.enzo.tinderfeo.presentation.preview.QuoteParameterProvider
import es.enzo.tinderfeo.presentation.screen.quote_details.components.ErrorBox
import es.enzo.tinderfeo.presentation.screen.quote_details.components.QuoteDetails
import es.enzo.tinderfeo.presentation.utils.share
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun QuoteDetailsScreen(
    quote: Quote?,
    modifier: Modifier = Modifier,
    onFavourite: (Quote) -> Unit = {},
    onBack: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBarWithBackNavigationButton(
                title = "Cita de ${quote?.author}",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .padding(innerPadding)
        ) {
            quote?.let {

                val context = LocalContext.current

                QuoteDetails(
                    quote = quote,
                    onFavouriteClick = onFavourite,
                    onShareClick = { quote.share(context) }
                )
            } ?: run {
                ErrorBox(modifier = Modifier.fillMaxSize())
            }
        }
    }
}

@Preview(
    showSystemUi = true
)
@Composable
private fun QuoteDetailsScreenPreview() {
    TinderFeoTheme(
        darkTheme = true,
        dynamicColor = true,
    ) {
        Surface {
            var quote by remember {
                mutableStateOf(QuoteProvider.programmingQuotes[1])
            }

            val toggleFavourite: (Quote) -> Unit = {
                quote = it.copy(isFavourite = !it.isFavourite)
            }
            QuoteDetailsScreen(
                quote,
                onFavourite = toggleFavourite
            )
        }
    }
}