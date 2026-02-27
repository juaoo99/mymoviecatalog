package com.example.mymoviecatalog.data.repository

import android.util.Log
import com.example.mymoviecatalog.data.api.MovieApiService
import com.example.mymoviecatalog.data.model.MovieDto
import com.example.mymoviecatalog.domain.repository.MovieRepository
import javax.inject.Inject
import com.example.mymoviecatalog.BuildConfig
class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService
) : MovieRepository {

    private val apiKey = BuildConfig.TMDB_API_KEY
    private val TAG = "API_CHECK"

    override suspend fun getPopularMovies(): List<MovieDto> {
        return try {
            val response = apiService.getPopular(apiKey)
            Log.d(TAG, "Sucesso: Recebidos ${response.results.size} filmes populares")

            // Log do título do primeiro filme para teste
            if (response.results.isNotEmpty()) {
                Log.d(TAG, "Primeiro filme: ${response.results[0].title}")
            }

            response.results
        } catch (e: Exception) {
            Log.e(TAG, "Erro na chamada getPopularMovies: ${e.message}")
            emptyList()
        }
    }

    override suspend fun getNowPlayingMovies(): List<MovieDto> {
        return try {
            apiService.getNowPlaying(apiKey).results
        } catch (e: Exception) { emptyList() }
    }

    override suspend fun getTopRatedMovies(): List<MovieDto> {
        return try {
            apiService.getTopRated(apiKey).results
        } catch (e: Exception) { emptyList() }
    }

    override suspend fun getUpcomingMovies(): List<MovieDto> {
        return try {
            apiService.getUpcoming(apiKey).results
        } catch (e: Exception) { emptyList() }
    }

    override suspend fun getMovieDetails(movieId: Int): MovieDto? {
        return try {
            apiService.getMovieDetails(movieId, apiKey)
        } catch (e: Exception) { null }
    }

    override suspend fun getSimilarMovies(movieId: Int): List<MovieDto> {
        return try {
            apiService.getSimilarMovies(movieId, apiKey).results
        } catch (e: Exception) { emptyList() }
    }
}