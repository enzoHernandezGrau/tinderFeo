package es.enzo.tinderfeo.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.enzo.tinderfeo.R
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
        onValueChange = onQueryCharge,
        placeholder = { Text(hint) },
        leadingIcon = {
            Icon(
                contentDescription = null,
                painter = painterResource(R.drawable.baseline_search_24),
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(
                    onClick = { onQueryCharge("") }
                ) {
                    Icon(
                        contentDescription = null,
                        painter = painterResource(R.drawable.baseline_clear_24)
                    )
                }
            }
        },
        modifier = modifier
            .padding(8.dp)
            .fillMaxWidth(),
        singleLine = true,
        shape = CircleShape,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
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
                hint = "Search...",
                onQueryCharge = { query = it }
            )
        }
    }
}