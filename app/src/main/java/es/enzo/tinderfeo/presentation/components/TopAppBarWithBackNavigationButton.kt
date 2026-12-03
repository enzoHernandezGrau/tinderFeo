package es.enzo.tinderfeo.presentation.components

import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.R

@Composable
fun TopAppBarWithBackNavigationButton(
    title: String,
    onBack: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    TopAppBar(
        modifier = modifier,
        navigationIcon = { BackButtonIcon(onClick = onBack) },
        title = { Text(title) }
    )
}

@Preview(showBackground = true, locale = "es")
@Composable
private fun TopAppBarWithBackNavigationButtonPreview() {
    TopAppBarWithBackNavigationButton(stringResource(R.string.about))
}