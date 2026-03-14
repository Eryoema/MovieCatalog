package com.student.moviecatalog

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StatsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stats)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Статистика"

        // Получаем данные из Intent
        val total   = intent.getIntExtra("TOTAL", 0)
        val movies  = intent.getIntExtra("MOVIES", 0)
        val serials = intent.getIntExtra("SERIALS", 0)
        val books   = intent.getIntExtra("BOOKS", 0)
        val avgRating = intent.getFloatExtra("AVG_RATING", 0f)

        findViewById<TextView>(R.id.tvStatsTotal).text      = "📊 Всего в каталоге: $total"
        findViewById<TextView>(R.id.tvStatsMovies).text     = "🎬 Фильмов: $movies"
        findViewById<TextView>(R.id.tvStatsSerials).text    = "📺 Сериалов: $serials"
        findViewById<TextView>(R.id.tvStatsBooks).text      = "📚 Книг: $books"
        findViewById<TextView>(R.id.tvStatsAvgRating).text  = "⭐ Средний рейтинг: ${"%.1f".format(avgRating)}"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}