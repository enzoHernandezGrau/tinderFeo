package es.enzo.tinderfeo.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object AboutScreenKey : NavKey

@Serializable
data object QuoteListScreenKey : NavKey

@Serializable
data class QuoteDetailsScreenKey(val QuoteId: Int) : NavKey
