package es.enzo.tinderfeo.presentation.screen.quote_list.components

import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.R
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun QuotesTopAppBar(modifier: Modifier = Modifier) {
    MediumTopAppBar(
        title = {
            Text(
                text = stringResource(R.string.app_name),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    )
}

@Preview
@Composable
private fun QuotesTopAppBarPreview() {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            QuotesTopAppBar()
        }
    }
}