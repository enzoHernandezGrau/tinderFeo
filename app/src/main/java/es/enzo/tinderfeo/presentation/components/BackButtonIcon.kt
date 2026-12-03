package es.enzo.tinderfeo.presentation.components

import android.graphics.drawable.shapes.Shape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.R

@Composable
fun BackButtonIcon(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow_back_24),
            contentDescription = stringResource(R.string.back)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun BackButtonIconPreview() {
    BackButtonIcon()
}