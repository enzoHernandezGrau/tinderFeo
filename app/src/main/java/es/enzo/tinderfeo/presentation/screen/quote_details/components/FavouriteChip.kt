package es.enzo.tinderfeo.presentation.screen.quote_details.components

import androidx.compose.material3.Icon
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import es.enzo.tinderfeo.R
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun FavouriteChip(
    modifier: Modifier = Modifier,
    isFavorite: Boolean = false,
    onClick: () -> Unit = {}
) {
    val lableText = "Favourites"
    val favouriteIcon =
        if (isFavorite) {
            R.drawable.baseline_favorite_24
        } else {
            R.drawable.baseline_favorite_border_24
        }

    SuggestionChip(
        modifier = modifier,
        onClick = onClick,
        label = { Text(text = lableText) },
        icon = {
            Icon(
                painter = painterResource(favouriteIcon),
                contentDescription = lableText
            )
        }
    )
}

@PreviewLightDark
@Preview
@Composable
private fun FavouriteChipPreview() {
    TinderFeoTheme {
        Surface {
            FavouriteChip(
                onClick = {}
            )
        }
    }
}
