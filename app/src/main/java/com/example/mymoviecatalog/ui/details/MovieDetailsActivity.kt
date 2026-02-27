package com.example.mymoviecatalog.ui.details

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.mymoviecatalog.databinding.ActivityMovieDetailsBinding
import com.example.mymoviecatalog.ui.adapter.MovieAdapter
import com.example.mymoviecatalog.ui.list.MovieViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MovieDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovieDetailsBinding
    private val viewModel: MovieViewModel by viewModels()

    // Passa um clique vazio para o adapter de similares por enquanto
    private val similarAdapter = MovieAdapter { movieId ->
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovieDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperar o ID enviado pela MainActivity
        val movieId = intent.getIntExtra("MOVIE_ID", -1)

        setupUI()
        setupRecyclerView()
        observeViewModel()

        if (movieId != -1) {
            viewModel.fetchMovieDetails(movieId)
        }
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener {
            finish() // Fecha a activity e volta para a anterior
        }
    }

    private fun setupRecyclerView() {
        binding.rvSimilarMovies.apply {
            layoutManager = LinearLayoutManager(
                this@MovieDetailsActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = similarAdapter
        }
    }

    private fun observeViewModel() {
        // Observar os detalhes do filme principal
        lifecycleScope.launch {
            viewModel.movieDetails.collect { movie ->
                movie?.let {
                    binding.tvDetailTitle.text = it.title
                    binding.tvOverview.text = it.overview

                    // Carregar imagem de fundo
                    Glide.with(this@MovieDetailsActivity)
                        .load("https://image.tmdb.org/t/p/w780${it.backdropPath}")
                        .into(binding.ivBackdrop)

                    // Carregar Poster Menor
                    Glide.with(this@MovieDetailsActivity)
                        .load("https://image.tmdb.org/t/p/w500${it.posterPath}")
                        .into(binding.ivDetailPoster)
                }
            }
        }

        // Observar filmes similares
        lifecycleScope.launch {
            viewModel.similarMovies.collect { movies ->
                if (movies.isNotEmpty()) {
                    similarAdapter.submitList(movies)
                }
            }
        }
    }
}