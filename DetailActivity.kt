package br.com.cinegratis.universal

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class DetailActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val title = intent.getStringExtra("title") ?: "Filme"
        val url = intent.getStringExtra("url") ?: return finish()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(28, 24, 28, 24)
            setBackgroundColor(Color.rgb(9, 11, 18))
        }
        root.addView(TextView(this).apply {
            text = "DETALHES DO FILME"
            textSize = 14f
            setTextColor(Color.LTGRAY)
        })
        root.addView(TextView(this).apply {
            text = "$title — ${intent.getIntExtra("year", 0)}"
            textSize = 27f
            setTextColor(Color.WHITE)
            setPadding(0, 12, 0, 12)
        })
        root.addView(TextView(this).apply {
            text = intent.getStringExtra("description") + "\n\nLicença: " + intent.getStringExtra("license")
            textSize = 16f
            setTextColor(Color.LTGRAY)
            setPadding(0, 0, 0, 22)
        })
        root.addView(Button(this).apply {
            text = "▶  ASSISTIR AGORA"
            isFocusable = true
            setOnClickListener {
                startActivity(Intent(this@DetailActivity, PlayerActivity::class.java).putExtra("title", title).putExtra("url", url))
            }
        })
        setContentView(root)
    }
}
