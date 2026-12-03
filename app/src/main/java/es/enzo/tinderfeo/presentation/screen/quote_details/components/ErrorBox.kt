package es.enzo.tinderfeo.presentation.screen.quote_details.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun ErrorBox(
    modifier: Modifier = Modifier,

    ) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Error: Cita no encontrada",
            fontSize = MaterialTheme.typography.headlineSmall.fontSize,
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Preview
@Composable
private fun ErrorBoxPreview() {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            ErrorBox()
        }
    }

}