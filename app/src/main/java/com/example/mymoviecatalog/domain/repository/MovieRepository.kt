package com.example.mymoviecatalog.domain.repository

import com.example.mymoviecatalog.data.model.MovieDto

interface MovieRepository {
    suspend fun getPopularMovies(): List<MovieDto>
    suspend fun getNowPlayingMovies(): List<MovieDto>
    suspend fun getTopRatedMovies(): List<MovieDto>
    suspend fun getUpcomingMovies(): List<MovieDto>
    suspend fun getMovieDetails(movieId: Int): MovieDto?
    suspend fun getSimilarMovies(movieId: Int): List<MovieDto>
}