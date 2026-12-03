package es.enzo.tinderfeo.presentation.screen

import android.content.res.Configuration
import androidx.compose.foundation.Image

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.R
import es.enzo.tinderfeo.presentation.components.TopAppBarWithBackNavigationButton
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun AboutScreen(
    modifier: Modifier = Modifier,
    onBack: ()->Unit = {}
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBarWithBackNavigationButton(
                title = stringResource(R.string.about),
                onBack = onBack
            )
        }

        ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.google_icon),
                contentDescription = null
            )
            Text("Acerca de la applicación")
            Text("Version 1.0")
            Text("Desarrollada por Enzo Hernánadez Grau")


        }
    }
}

@Preview(
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun AboutScreenPreview() {
    TinderFeoTheme {
        AboutScreen()
    }
}