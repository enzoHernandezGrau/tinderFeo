package es.enzo.tinderfeo.presentation.screen.quote_list

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.screen.quote_list.components.FilteredQuoteList
import es.enzo.tinderfeo.presentation.screen.quote_list.components.QuotesTopAppBar
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun QuoteListScreen(
    quotes: List<Quote>,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = { QuotesTopAppBar(isFavouriteOn = false) }
    ) { innerPadding ->
        FilteredQuoteList(
            quotes = quotes,
            modifier = modifier
                .padding(innerPadding)
        )
    }
}

@Preview
@Composable
private fun QuoteListScreenPreview() {
    TinderFeoTheme(darkTheme = true) {
        QuoteListScreen()
    }
}