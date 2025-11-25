package com.bignerdranch.android.tv_3_1

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView

import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class QuestsActivity : Activity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var spinner: Spinner
    private lateinit var searchButton: Button
    private lateinit var searchText: EditText
    private lateinit var movieDetailsLayout: ScrollView
    private lateinit var movieTitleText: TextView
    private lateinit var movieDescriptionText: TextView
    private lateinit var backButton: Button
    private lateinit var movieDetailImage: ImageView
    private lateinit var movieGenreText: TextView

    private val allMovies = listOf(
        Movie("Звёздные войны", "Использует элементы научной фантастики, футуристические технологии, инопланетные цивилизации или фэнтезийные элементы", R.drawable.film2, "Фантастика"),
        Movie("Дюна: Часть вторая", "Эпическая сага о власти, религии и выживании в суровом мире пустынной планеты Арракис", R.drawable.film4, "Фантастика"),
        Movie("Индиана Джонс: В поисках утраченного ковчега", "Сосредоточен на динамичных действиях, погонях, драках и борьбе", R.drawable.film5, "Боевики"),
        Movie("Побег из Шоушенка", "Несправедливо осужденный банкир находит надежду и дружбу в тюрьме Шоушенк, планируя свой побег на протяжении многих лет", R.drawable.film6, "Драма"),
        Movie("Я бы тебя пнула, если бы могла", "Фильм исследует темы ответственности, давления и выгорания через призму сюрреалистичных и драматических событий", R.drawable.film1, "Драма"),
        Movie("1+1", "История дружбы между богатым аристократом, прикованным к инвалидному креслу, и его сиделкой – молодым человеком из бедного района с криминальным прошлым", R.drawable.film3, "Комедии")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quests)
        recyclerView = findViewById(R.id.rvMovies)
        spinner = findViewById(R.id.spinnerChannels)
        searchButton = findViewById(R.id.btnSearch)
        searchText = findViewById(R.id.searchText)
        movieDetailImage = findViewById(R.id.movieDetailImage)
        movieDetailsLayout = findViewById(R.id.movieDetailsLayout)
        movieTitleText = findViewById(R.id.movieTitleText)
        movieDescriptionText = findViewById(R.id.movieDescriptionText)
        backButton = findViewById(R.id.backButton)
        movieGenreText = findViewById(R.id.movieGenreText)

        setupRecyclerView()
        setupSpinner()
        setupSearch()
        showMovieList()
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = GridLayoutManager(this, 2)
    }

    private fun setupSpinner() {
        val channels = arrayOf("Все каналы", "Фантастика", "Боевики", "Драма", "Комедии")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, channels)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                filterMovies(channels[position])
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun setupSearch() {
        searchButton.setOnClickListener {
            val query = searchText.text.toString()
            if (query.isNotEmpty()) {
                searchMovies(query)
            } else {
                showAllMovies()
            }
        }

        backButton.setOnClickListener {
            showMovieList()
        }
    }

    private fun filterMovies(channel: String) {
        val filtered = if (channel == "Все каналы") {
            allMovies
        } else {
            allMovies.filter { it.genre == channel }
        }
        showMovies(filtered)
    }

    private fun searchMovies(query: String) {
        val results = allMovies.filter {
            it.title.contains(query, true) || it.description.contains(query, true)
        }
        showMovies(results)

        if (results.isEmpty()) {
            Toast.makeText(this, "Ничего не найдено", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showAllMovies() {
        showMovies(allMovies)
    }

    private fun showMovies(movies: List<Movie>) {
        val adapter = MovieAdapter(movies) { movie ->
            showMovieDetails(movie)
        }
        recyclerView.adapter = adapter
    }
    private fun showMovieDetails(movie: Movie) {
        movieTitleText.text = movie.title
        movieDescriptionText.text = movie.description
        movieGenreText.text = "Жанр: ${movie.genre}"
        movieDetailImage.setImageResource(movie.imageResId)
        movieDetailsLayout.visibility = View.VISIBLE
        recyclerView.visibility = View.GONE
    }

    private fun showMovieList() {
        movieDetailsLayout.visibility = View.GONE
        recyclerView.visibility = View.VISIBLE
        showAllMovies()
    }
}