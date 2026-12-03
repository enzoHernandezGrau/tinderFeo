package es.enzo.tinderfeo.presentation.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import es.enzo.tinderfeo.data.QuoteProvider
import es.enzo.tinderfeo.domain.model.Quote

class QuoteParameterProvider : PreviewParameterProvider<Quote>  {
    override val values: Sequence<Quote>
        get() = QuoteProvider.programmingQuotes.asSequence()
}