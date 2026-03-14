package com.student.moviecatalog

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Переменные для хранения ссылок на View-элементы
    private lateinit var btnOpenCatalog: Button
    private lateinit var tvWelcome: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация: находим View по ID из XML
        btnOpenCatalog = findViewById(R.id.btnOpenCatalog)
        tvWelcome = findViewById(R.id.tvWelcome)

        // Вызываем функцию настройки кнопки
        setupButton()

        // Запускаем анимацию приветственного текста
        animateWelcomeText()
    }

    // Функция настройки обработчика нажатия кнопки
    private fun setupButton() {
        btnOpenCatalog.setOnClickListener {
            // Intent — механизм перехода между Activity
            // this — текущий контекст, CatalogActivity::class.java — куда переходим
            val intent = Intent(this, CatalogActivity::class.java)
            startActivity(intent)
        }
    }

    // Функция анимации — делает текст видимым с плавным появлением
    private fun animateWelcomeText() {
        tvWelcome.alpha = 0f  // Начальная прозрачность: полностью прозрачный
        tvWelcome.animate()
            .alpha(1f)        // Конечная прозрачность: полностью видимый
            .setDuration(1500) // Длительность: 1.5 секунды
            .start()
    }
}