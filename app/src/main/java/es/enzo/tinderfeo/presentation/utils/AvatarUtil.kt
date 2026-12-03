package es.enzo.tinderfeo.presentation.utils


fun String.avatarInitials() =
    trim()
        .split("\\s+".toRegex())
        .filter { word -> word.isNotBlank() }
        .let { words ->
            when (words.size) {
                0 -> ""
                1 -> words.first()
                else -> "${words.first().substring(0, 1)}${words.last().take(1)}"
            }
        }
        .uppercase()