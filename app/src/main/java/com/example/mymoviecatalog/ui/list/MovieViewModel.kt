package com.example.mymoviecatalog.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mymoviecatalog.data.model.MovieDto
import com.example.mymoviecatalog.domain.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    // --- Listas da MainActivity ---
    private val _popularMovies = MutableStateFlow<List<MovieDto>>(emptyList())
    val popularMovies: StateFlow<List<MovieDto>> = _popularMovies.asStateFlow()

    private val _nowPlayingMovies = MutableStateFlow<List<MovieDto>>(emptyList())
    val nowPlayingMovies: StateFlow<List<MovieDto>> = _nowPlayingMovies.asStateFlow()

    private val _topRatedMovies = MutableStateFlow<List<MovieDto>>(emptyList())
    val topRatedMovies: StateFlow<List<MovieDto>> = _topRatedMovies.asStateFlow()

    private val _upcomingMovies = MutableStateFlow<List<MovieDto>>(emptyList())
    val upcomingMovies: StateFlow<List<MovieDto>> = _upcomingMovies.asStateFlow()

    // --- Estados da MovieDetailsActivity ---
    private val _movieDetails = MutableStateFlow<MovieDto?>(null)
    val movieDetails: StateFlow<MovieDto?> = _movieDetails.asStateFlow()

    private val _similarMovies = MutableStateFlow<List<MovieDto>>(emptyList())
    val similarMovies: StateFlow<List<MovieDto>> = _similarMovies.asStateFlow()

    // --- Estado de Erro ---
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        fetchAllCategories()
    }

    private fun fetchAllCategories() {
        fetchPopularMovies()
        fetchNowPlayingMovies()
        fetchTopRatedMovies()
        fetchUpcomingMovies()
    }

    fun fetchMovieDetails(movieId: Int) {
        viewModelScope.launch {
            try {
                val movie = repository.getPopularMovies().find { it.id == movieId }
                _movieDetails.value = movie

                val similar = repository.getSimilarMovies(movieId)
                _similarMovies.value = similar
            } catch (e: Exception) {
                _errorMessage.value = "Erro ao carregar detalhes do filme"
            }
        }
    }

    private fun fetchPopularMovies() {
        viewModelScope.launch {
            try {
                _popularMovies.value = repository.getPopularMovies()
            } catch (e: Exception) { _errorMessage.value = "Erro nos populares" }
        }
    }

    private fun fetchNowPlayingMovies() {
        viewModelScope.launch {
            try {
                _nowPlayingMovies.value = repository.getNowPlayingMovies()
            } catch (e: Exception) { _errorMessage.value = "Erro no Now Playing" }
        }
    }

    private fun fetchTopRatedMovies() {
        viewModelScope.launch {
            try {
                _topRatedMovies.value = repository.getTopRatedMovies()
            } catch (e: Exception) { _errorMessage.value = "Erro no Top Rated" }
        }
    }

    private fun fetchUpcomingMovies() {
        viewModelScope.launch {
            try {
                _upcomingMovies.value = repository.getUpcomingMovies()
            } catch (e: Exception) { _errorMessage.value = "Erro no Upcoming" }
        }
    }
}