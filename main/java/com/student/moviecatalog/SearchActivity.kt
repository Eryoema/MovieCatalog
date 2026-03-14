package com.student.moviecatalog

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchActivity : AppCompatActivity() {

    private lateinit var etSearch: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvNoResults: TextView

    private val filteredList = mutableListOf<Item>()
    private lateinit var adapter: CatalogAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "🔍 Поиск"

        etSearch     = findViewById(R.id.etSearch)
        recyclerView = findViewById(R.id.rvSearchResults)
        tvNoResults  = findViewById(R.id.tvNoResults)

        // Получаем весь список из CatalogActivity через companion object
        val allItems = DataHolder.itemList

        adapter = CatalogAdapter(filteredList) { }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Поиск в реальном времени — срабатывает при каждом вводе буквы
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim().lowercase()
                filterItems(allItems, query)
            }
        })

        // Показываем все элементы при открытии
        filterItems(allItems, "")
    }

    // Функция фильтрации — ищет по названию и жанру
    private fun filterItems(allItems: List<Item>, query: String) {
        filteredList.clear()

        val results = if (query.isEmpty()) {
            allItems  // Если поле пустое — показываем всё
        } else {
            allItems.filter { item ->
                item.title.lowercase().contains(query) ||
                        item.genre.lowercase().contains(query) ||
                        item.type.lowercase().contains(query)
            }
        }

        filteredList.addAll(results)
        adapter.notifyDataSetChanged()

        // Показываем "Ничего не найдено" если список пустой
        if (filteredList.isEmpty()) {
            tvNoResults.visibility  = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            tvNoResults.visibility  = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}