package es.enzo.tinderfeo.presentation.screen.quote_list.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.enzo.tinderfeo.R

import es.enzo.tinderfeo.domain.model.Quote
import es.enzo.tinderfeo.presentation.preview.QuoteParameterProvider
import es.enzo.tinderfeo.presentation.utils.avatarColor
import es.enzo.tinderfeo.presentation.utils.avatarInitials
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

private val robotoCondensedFont = FontFamily(
    Font(
        R.font.roboto_condensed_bold,
        weight = FontWeight.Bold
    )
)

@Composable
fun QuoteAvatar(
    modifier: Modifier = Modifier,
    quote: Quote,
    size: Dp = 52.dp,
    color: Color = quote.author.avatarColor()
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = quote.author.avatarInitials(),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontFamily = robotoCondensedFont,
            letterSpacing = (-0).sp,
            style = MaterialTheme.typography.headlineMedium,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun QuoteAvatarPreview(
    @PreviewParameter(
        QuoteParameterProvider::class,
        limit = 10
    ) quote: Quote
) {
    TinderFeoTheme(darkTheme = true) {
        QuoteAvatar(
            quote = quote,
            color = quote.author.avatarColor()
        )
    }
}