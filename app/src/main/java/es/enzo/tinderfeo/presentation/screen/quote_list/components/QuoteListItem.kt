package es.enzo.tinderfeo.presentation.screen.quote_list.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.enzo.tinderfeo.R
import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.preview.QuoteParameterProvider
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme


@Composable
fun QuoteListItem(
    modifier: Modifier = Modifier,
    quote: Quote,
    onQuoteClick: (Quote) -> Unit = {},
    onFavouriteClick: (Quote) -> Unit = {}
) {
    Row(
        modifier = modifier
            .height(IntrinsicSize.Max)
            .clip(MaterialTheme.shapes.medium)
            .clickable { onQuoteClick(quote) }
            .padding(vertical = 8.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement
            .spacedBy(16.dp, alignment = Alignment.Start)
    ) {
        QuoteAvatar(quote = quote)
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = quote.text,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.align(Alignment.End),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = quote.author,
                    color = MaterialTheme.colorScheme.primary,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.SemiBold
                )
                Icon(
                    painter = painterResource(R.drawable.baseline_star_border_24),
                    contentDescription = "Favourite",
                    modifier = Modifier.clickable {
                        onFavouriteClick(quote)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuoteListItemPreview(
    @PreviewParameter(
        QuoteParameterProvider::class, limit = 5
    ) quote: Quote
) {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            QuoteListItem(
                quote = quote
            )
        }
    }
}