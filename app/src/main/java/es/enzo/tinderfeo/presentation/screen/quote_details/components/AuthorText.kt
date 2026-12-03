package es.enzo.tinderfeo.presentation.screen.quote_details.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun AuthorText(
    modifier: Modifier = Modifier,
    text: String
) {
    Text(
        text=text,
        modifier = modifier,
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

@PreviewLightDark
@Preview
@Composable
private fun AuthorTextPreview() {
    TinderFeoTheme {
        Surface{
            AuthorText(text = "lol")
        }
    }
}