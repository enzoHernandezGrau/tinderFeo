package es.enzo.tinderfeo.presentation.screen.quote_list

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.preview.QuoteListParameterProvider
import es.enzo.tinderfeo.presentation.screen.quote_list.components.FilteredQuoteList
import es.enzo.tinderfeo.presentation.screen.quote_list.components.QuotesTopAppBar
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun QuoteListScreen(
    quotes: List<Quote>,
    modifier: Modifier = Modifier,
    onQuoteSelection: (Quote) -> Unit = {},
    onQUoteRandom: () -> Unit = {},
    onFavourite: (Quote) -> Unit = {},
    onAbout: () -> Unit = {}
) {
    val scrollBehaviour = TopAppBarDefaults.enterAlwaysScrollBehavior()

    var toggleSearchBar by rememberSaveable { mutableStateOf(false) }
    var toggleFilterFavourites by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier
            .nestedScroll(scrollBehaviour.nestedScrollConnection),
        topBar = {
            QuotesTopAppBar(
                scrollBehavior = scrollBehaviour,
                onSearch = { toggleSearchBar = !toggleSearchBar },
                isFavouriteOn = toggleFilterFavourites,
                onFavourite = { toggleFilterFavourites = !toggleFilterFavourites },
                onAbout = onAbout
            )
        }
    ) { innerPadding ->
        FilteredQuoteList(
            isSearchBarVisible = toggleSearchBar,
            quotes = quotes,
            modifier = modifier
                .padding(innerPadding),
            onQuoteSelected = onQuoteSelection,
            onFavourite = onFavourite
        )
    }
}

@Preview
@Composable
private fun QuoteListScreenPreview(
    @PreviewParameter(
        QuoteListParameterProvider::class
    ) quotes: List<Quote>
) {

    TinderFeoTheme(darkTheme = true) {
        QuoteListScreen(quotes = quotes)
    }
}