package com.student.moviecatalog

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CatalogActivity : AppCompatActivity() {

    private lateinit var etTitle: EditText
    private lateinit var etGenre: EditText
    private lateinit var etRating: EditText
    private lateinit var btnAdd: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var spinnerType: Spinner
    private lateinit var tvEmpty: TextView

    private val itemList = mutableListOf<Item>()
    private lateinit var adapter: CatalogAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Мой каталог"

        initViews()
        setupSpinner()
        setupRecyclerView()
        setupAddButton()
    }

    // Меню с кнопками "Статистика" и "О приложении"
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menu?.add(0, 1, 0, "📈 Статистика")
        menu?.add(0, 2, 1, "🔍 Поиск")          // ← новая кнопка
        menu?.add(0, 3, 2, "ℹ️ О приложении")
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            1 -> { openStats(); true }
            2 -> { startActivity(Intent(this, SearchActivity::class.java)); true }  // ← новый
            3 -> { startActivity(Intent(this, AboutActivity::class.java)); true }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun openStats() {
        val movies  = itemList.count { it.type == "Фильм" }
        val serials = itemList.count { it.type == "Сериал" }
        val books   = itemList.count { it.type == "Книга" }
        val avg     = if (itemList.isEmpty()) 0f
        else itemList.map { it.rating }.average().toFloat()

        val intent = Intent(this, StatsActivity::class.java).apply {
            putExtra("TOTAL",      itemList.size)
            putExtra("MOVIES",     movies)
            putExtra("SERIALS",    serials)
            putExtra("BOOKS",      books)
            putExtra("AVG_RATING", avg)
        }
        startActivity(intent)
    }

    private fun initViews() {
        etTitle      = findViewById(R.id.etTitle)
        etGenre      = findViewById(R.id.etGenre)
        etRating     = findViewById(R.id.etRating)
        btnAdd       = findViewById(R.id.btnAdd)
        recyclerView = findViewById(R.id.recyclerView)
        spinnerType  = findViewById(R.id.spinnerType)
        tvEmpty      = findViewById(R.id.tvEmpty)

        findViewById<android.widget.Button>(R.id.btnSearch).setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnStats).setOnClickListener {
            openStats()
        }
        findViewById<android.widget.Button>(R.id.btnAbout).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }

    private fun setupSpinner() {
        val types = arrayOf("Фильм", "Сериал", "Книга")
        val spinnerAdapter = ArrayAdapter(this,
            android.R.layout.simple_spinner_item, types)
        spinnerAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item)
        spinnerType.adapter = spinnerAdapter
    }

    private fun setupRecyclerView() {
        adapter = CatalogAdapter(itemList) { item ->
            // Переход на DetailActivity при нажатии на карточку
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("TITLE",  item.    title)
                putExtra("GENRE",  item.genre)
                putExtra("RATING", item.rating)
                putExtra("TYPE",   item.type)
            }
            startActivity(intent)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupAddButton() {
        btnAdd.setOnClickListener {
            val title     = etTitle.text.toString().trim()
            val genre     = etGenre.text.toString().trim()
            val ratingStr = etRating.text.toString().trim()
            val type      = spinnerType.selectedItem.toString()

            if (!validateInputs(title, genre, ratingStr)) return@setOnClickListener

            val newItem = Item(title, genre, ratingStr.toFloat(), type)
            adapter.addItem(newItem)
            DataHolder.itemList.add(newItem)
            clearInputFields()
            updateEmptyView()
            Toast.makeText(this, "✅ «$title» добавлен!", Toast.LENGTH_SHORT).show()
            recyclerView.scrollToPosition(itemList.size - 1)
        }
    }

    private fun validateInputs(title: String, genre: String, ratingStr: String): Boolean {
        if (title.isEmpty()) {
            etTitle.error = "Введите название!"
            etTitle.requestFocus()
            return false
        }
        if (title.length < 2) {
            etTitle.error = "Слишком короткое!"
            return false
        }
        if (genre.isEmpty()) {
            etGenre.error = "Введите жанр!"
            etGenre.requestFocus()
            return false
        }
        if (ratingStr.isEmpty()) {
            etRating.error = "Введите рейтинг!"
            etRating.requestFocus()
            return false
        }
        val rating = ratingStr.toFloatOrNull()
        if (rating == null || rating < 1f || rating > 10f) {
            etRating.error = "Рейтинг от 1 до 10"
            Toast.makeText(this, "❌ Рейтинг должен быть от 1 до 10!", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun clearInputFields() {
        etTitle.text.clear()
        etGenre.text.clear()
        etRating.text.clear()
        etTitle.requestFocus()
    }

    private fun updateEmptyView() {
        if (itemList.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}