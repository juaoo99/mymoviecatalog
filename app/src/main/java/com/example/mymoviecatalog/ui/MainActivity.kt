package com.example.mymoviecatalog.ui.list

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mymoviecatalog.databinding.ActivityMainBinding
import com.example.mymoviecatalog.ui.adapter.MovieAdapter
import com.example.mymoviecatalog.ui.details.MovieDetailsActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MovieViewModel by viewModels()

    // lógica de clique para abrir detalhes
    private val popularAdapter = MovieAdapter { movieId -> openMovieDetails(movieId) }
    private val upcomingAdapter = MovieAdapter { movieId -> openMovieDetails(movieId) }
    private val nowPlayingAdapter = MovieAdapter { movieId -> openMovieDetails(movieId) }
    private val topRatedAdapter = MovieAdapter { movieId -> openMovieDetails(movieId) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerViews()
        observeViewModel()
    }

    //  navegar para a tela de detalhes
    private fun openMovieDetails(movieId: Int) {
        val intent = Intent(this, MovieDetailsActivity::class.java).apply {
            putExtra("MOVIE_ID", movieId)
        }
        startActivity(intent)
    }

    private fun setupRecyclerViews() {
        binding.rvPopular.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = popularAdapter
        }

        binding.rvNowPlaying.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = nowPlayingAdapter
        }

        binding.rvUpcoming.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = upcomingAdapter
        }

        binding.rvTopRated.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = topRatedAdapter
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.popularMovies.collect { movies ->
                if (movies.isNotEmpty()) {
                    popularAdapter.submitList(movies)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.nowPlayingMovies.collect { movies ->
                if (movies.isNotEmpty()) {
                    nowPlayingAdapter.submitList(movies)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.upcomingMovies.collect { movies ->
                if (movies.isNotEmpty()) {
                    upcomingAdapter.submitList(movies)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.topRatedMovies.collect { movies ->
                if (movies.isNotEmpty()) {
                    topRatedAdapter.submitList(movies)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.errorMessage.collect { message ->
                message?.let {
                    Toast.makeText(this@MainActivity, it, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}