package es.enzo.tinderfeo.presentation.screen.quote_list.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.components.SearchBar
import es.enzo.tinderfeo.presentation.preview.QuoteListParameterProvider
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun FilteredQuoteList(
    isSearchBarVisible: Boolean,
    quotes: List<Quote>,
    modifier: Modifier = Modifier,
    onQuoteSelected: (Quote) -> Unit = {},
    onFavourite: (Quote) -> Unit = {}
) {
    val filteredQuotes = quotes
    var query by rememberSaveable { mutableStateOf("") }
    LazyColumn(modifier = modifier) {
        if (isSearchBarVisible) item {
            SearchBar(
                query = query,
                hint = "Buscar cita por autor",
                onQueryCharge = { query = it }
            )
        }

        items(filteredQuotes) { quote ->
            QuoteListItem(
                quote = quote,
                modifier = Modifier
                    .padding(horizontal = 6.dp, vertical = 2.dp),
                onQuoteClick = onQuoteSelected,
                onFavouriteClick = onFavourite
            )

        }

    }
}

@Preview
@Composable
private fun FilteredQuoteListPreview(
    @PreviewParameter(
        QuoteListParameterProvider::class
    ) quotes: List<Quote>
) {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            FilteredQuoteList(quotes = quotes, isSearchBarVisible = true)
        }
    }
}