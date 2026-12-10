package es.enzo.tinderfeo.presentation.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import es.enzo.tinderfeo.data.QuoteProvider
import es.enzo.tinderfeo.domain.model.Quote

class QuoteListParameterProvider: PreviewParameterProvider<List<Quote>> {
    override val values: Sequence<List<Quote>>
        get() = sequenceOf(QuoteProvider.programmingQuotes)
}