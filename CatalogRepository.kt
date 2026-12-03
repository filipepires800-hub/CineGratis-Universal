package br.com.cinegratis.universal

import android.content.Context
import org.json.JSONObject

object CatalogRepository {
    fun load(context: Context): List<Movie> {
        val json = context.assets.open("catalog.json").bufferedReader().use { it.readText() }
        val root = JSONObject(json)
        val array = root.getJSONArray("movies")
        return (0 until array.length()).map { index ->
            val item = array.getJSONObject(index)
            val genresJson = item.getJSONArray("genres")
            val genres = (0 until genresJson.length()).map { genresJson.getString(it) }
            Movie(
                id = item.getString("id"),
                title = item.getString("title"),
                year = item.getInt("year"),
                genres = genres,
                description = item.getString("description"),
                streamUrl = item.getString("streamUrl"),
                license = item.getString("license")
            )
        }
    }
}
