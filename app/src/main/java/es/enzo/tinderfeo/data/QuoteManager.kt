package es.enzo.tinderfeo.data

import androidx.compose.runtime.mutableStateListOf
import es.enzo.tinderfeo.domain.model.Quote


object QuoteManager {
    val quotes = mutableStateListOf(
        *QuoteProvider.programmingQuotes.toTypedArray()
    )

    fun toggleFavourite(id: Int) =
        quotes.indexOfFirst { it.id == id }.also {index ->
            if (index != -1) {
                quotes[index].let {
                    quotes[index] = it.copy(isFavourite = !it.isFavourite)
                }
            }
        }

    fun filteredQuote(query: String): List<Quote> =
        if (query.isNotBlank()) {
            quotes.filter {
                it.author.contains(query, ignoreCase = true) || it.text.contains(query, ignoreCase = true)
            }
        } else {
            quotes
        }


    fun getQuoteById(id: Int): Quote? = quotes.find { it.id == id }
}