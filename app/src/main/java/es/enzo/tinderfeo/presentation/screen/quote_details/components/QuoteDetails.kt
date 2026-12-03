package es.enzo.tinderfeo.presentation.screen.quote_details.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.preview.QuoteParameterProvider
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun QuoteDetails(
    modifier: Modifier = Modifier,
    quote: Quote,
    onFavouriteClick: (Quote) -> Unit = {},
    onShareClick: (Quote) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp, vertical = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        QuoteImage(
            quote = quote,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
        QuoteText(
            quoteText = quote.text,
            modifier = Modifier.height(150.dp)
        )
        AuthorText(
            text = quote.author,
            modifier = Modifier.align(Alignment.End)
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FavouriteChip(
                isFavorite = quote.isFavourite,
                onClick = { onFavouriteClick(quote) }
            )
            ShareChip(
                onClick = {onShareClick(quote)}
            )
        }
    }
}

@Preview
@Composable
private fun QuoteDetailsPreview(
    @PreviewParameter(QuoteParameterProvider::class)
    quote: Quote
) {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            QuoteDetails(quote = quote)
        }
    }
}
