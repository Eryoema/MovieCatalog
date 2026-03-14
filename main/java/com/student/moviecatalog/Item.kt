package com.student.moviecatalog

// Data class — специальный класс Kotlin для хранения данных
// Kotlin автоматически создаёт toString(), equals(), copy()
data class Item(
    val title: String,      // Название фильма/книги
    val genre: String,      // Жанр
    val rating: Float,      // Рейтинг от 1 до 10
    val type: String        // Тип: "Фильм", "Сериал" или "Книга"
)