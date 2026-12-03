package es.enzo.tinderfeo.domain.model

data class Quote(
    val id: Int,
    val text: String,
    val author: String,
    val isFavourite: Boolean = false
)
