package com.student.moviecatalog

// Singleton объект — один на всё приложение
// Хранит общий список элементов каталога
object DataHolder {
    val itemList = mutableListOf<Item>()
}