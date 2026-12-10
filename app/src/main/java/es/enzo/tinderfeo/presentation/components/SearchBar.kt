package es.enzo.tinderfeo.presentation.components

import androidx.compose.material3.Surface
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    query: String,
    hint: String,
    onQueryCharge: (String) -> Unit = {}
) {
    TextField(
        value = query,
        onValueChange = onQueryCharge
    )
}

@Preview
@Composable
private fun SearchBarPreview() {
    TinderFeoTheme(darkTheme = true) {

        var query by remember { mutableStateOf("") }

        Surface {
            SearchBar(
                query = query,
                hint = "lol",
                onQueryCharge = {query = it}
            )
        }
    }
}