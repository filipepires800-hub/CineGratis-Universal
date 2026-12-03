package br.com.cinegratis.universal

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 11, 18)
    private val panel = Color.rgb(29, 33, 45)
    private val red = Color.rgb(242, 13, 38)
    private lateinit var list: LinearLayout
    private lateinit var allMovies: List<Movie>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        allMovies = try { CatalogRepository.load(this) } catch (_: Exception) { emptyList() }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(24, 22, 24, 18)
        }
        root.addView(TextView(this).apply {
            text = "▶ CineGrátis Universal"
            textSize = 27f
            setTextColor(Color.WHITE)
            setPadding(0, 0, 0, 5)
        })
        root.addView(TextView(this).apply {
            text = "Filmes gratuitos • Catálogo demonstrativo • Player próprio"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 0, 0, 16)
        })
        val search = EditText(this).apply {
            hint = "Buscar filme ou gênero"
            setSingleLine(true)
            textSize = 16f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setPadding(14, 8, 14, 8)
            setBackgroundColor(panel)
        }
        root.addView(search, LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT))
        list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val scroll = ScrollView(this).apply { isFillViewport = true; addView(list) }
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        search.addTextChangedListener(SimpleTextWatcher { filter(it) })
        setContentView(root)
        render(allMovies)
    }

    private fun filter(query: String) {
        val q = query.trim().lowercase()
        render(if (q.isEmpty()) allMovies else allMovies.filter {
            it.title.lowercase().contains(q) || it.genres.any { g -> g.lowercase().contains(q) } || it.year.toString().contains(q)
        })
    }

    private fun render(movies: List<Movie>) {
        list.removeAllViews()
        val heading = TextView(this).apply {
            text = "Catálogo disponível (${movies.size})"
            textSize = 20f
            setTextColor(Color.WHITE)
            setPadding(0, 18, 0, 12)
        }
        list.addView(heading)
        movies.forEach { movie ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 14, 16, 14)
                setBackgroundColor(panel)
                isFocusable = true
            }
            card.addView(TextView(this).apply {
                text = "${movie.title}  •  ${movie.year}"
                textSize = 19f
                setTextColor(Color.WHITE)
            })
            card.addView(TextView(this).apply {
                text = movie.genres.joinToString(" • ") + "\n" + movie.description
                textSize = 14f
                setTextColor(Color.LTGRAY)
                setPadding(0, 7, 0, 10)
            })
            card.addView(Button(this).apply {
                text = "ASSISTIR"
                isFocusable = true
                setOnClickListener { openMovie(movie) }
            })
            card.setOnClickListener { openMovie(movie) }
            list.addView(card, LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = 14 })
        }
        if (movies.isEmpty()) list.addView(TextView(this).apply {
            text = "Nenhum título encontrado."
            setTextColor(Color.LTGRAY)
            textSize = 16f
        })
        list.addView(TextView(this).apply {
            text = "Aviso: esta versão vem com títulos de demonstração. Filmes comerciais e lançamentos só entram com licença/autorização de exibição. O catálogo ainda não tem servidor de atualização automática."
            textSize = 12f
            setTextColor(Color.GRAY)
            setPadding(0, 12, 0, 20)
        })
    }

    private fun openMovie(movie: Movie) {
        startActivity(Intent(this, DetailActivity::class.java).apply {
            putExtra("title", movie.title)
            putExtra("year", movie.year)
            putExtra("description", movie.description)
            putExtra("license", movie.license)
            putExtra("url", movie.streamUrl)
        })
    }
}
