package es.enzo.tinderfeo.navigation

import kotlinx.serialization.Serializable

@Serializable
data object AboutScreenKey

@Serializable
data object QuoteListScreenKey

@Serializable
data class QuoteDetailsScreenKey(val QuoteId: Int)
