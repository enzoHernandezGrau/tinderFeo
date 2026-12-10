package es.enzo.tinderfeo.presentation.screen.quote_list.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.components.SearchBar
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun FilteredQuoteList(
    quotes: List<Quote>,
    modifier: Modifier = Modifier
) {
    val filteredQuotes = quotes
    var query by rememberSaveable { mutableStateOf("") }
    LazyColumn(modifier = modifier) {
        item {
            SearchBar(
                query = query,
                hint = "Buscar cita por autor",
                onQueryCharge = { query = it }
            )
        }

    }
}

@Preview
@Composable
private fun FilteredQuoteListPreview() {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            FilteredQuoteList()
        }
    }
}