package com.student.moviecatalog

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Подробнее"

        // Получаем данные переданные через Intent
        val title  = intent.getStringExtra("TITLE")  ?: "Без названия"
        val genre  = intent.getStringExtra("GENRE")  ?: "-"
        val rating = intent.getFloatExtra("RATING", 0f)
        val type   = intent.getStringExtra("TYPE")   ?: "-"

        // Заполняем View
        findViewById<TextView>(R.id.tvDetailTitle).text  = title
        findViewById<TextView>(R.id.tvDetailGenre).text  = "Жанр: $genre"
        findViewById<TextView>(R.id.tvDetailRating).text = "⭐ Рейтинг: $rating / 10"
        findViewById<TextView>(R.id.tvDetailType).text   = type

        // Иконка
        val icon = when (type) {
            "Фильм"  -> R.drawable.ic_movie
            "Сериал" -> R.drawable.ic_serial
            "Книга"  -> R.drawable.ic_book
            else     -> R.drawable.ic_movie
        }
        findViewById<ImageView>(R.id.ivDetailIcon).setImageResource(icon)

        // Оценка словами
        val comment = when {
            rating >= 9f -> "🏆 Шедевр!"
            rating >= 7f -> "👍 Отличное!"
            rating >= 5f -> "😐 Неплохое"
            else         -> "👎 Слабое"
        }
        findViewById<TextView>(R.id.tvDetailComment).text = comment
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}