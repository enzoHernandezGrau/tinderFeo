package es.enzo.tinderfeo.presentation.screen.quote_details.components

import androidx.compose.material3.Icon
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import es.enzo.tinderfeo.R
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun ShareChip(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    val labelText = stringResource(R.string.share)
    SuggestionChip(
        modifier = modifier,
        onClick = onClick,
        label = { Text(text = labelText) },
        icon = {
            Icon(
                painter = painterResource(R.drawable.baseline_share_24),
                contentDescription = labelText
            )
        }
    )

}

@PreviewLightDark
@Preview
@Composable
private fun ShareChipPreview() {
    TinderFeoTheme {
        Surface {
            ShareChip(
                modifier = Modifier,
                onClick = {}
                )
        }
    }
}