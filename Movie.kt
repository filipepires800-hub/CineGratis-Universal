package br.com.cinegratis.universal

data class Movie(
    val id: String,
    val title: String,
    val year: Int,
    val genres: List<String>,
    val description: String,
    val streamUrl: String,
    val license: String
)
