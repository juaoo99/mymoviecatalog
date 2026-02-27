package com.example.mymoviecatalog.data.api

import com.example.mymoviecatalog.data.model.MovieDto
import com.example.mymoviecatalog.data.model.MovieListResponse
import com.example.mymoviecatalog.data.model.ReviewResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApiService {

    // Endpoints para a tela de listas
    @GET("movie/now_playing")
    suspend fun getNowPlaying(@Query("api_key") apiKey: String): MovieListResponse

    @GET("movie/top_rated")
    suspend fun getTopRated(@Query("api_key") apiKey: String): MovieListResponse

    @GET("movie/upcoming")
    suspend fun getUpcoming(@Query("api_key") apiKey: String): MovieListResponse

    @GET("movie/popular")
    suspend fun getPopular(@Query("api_key") apiKey: String): MovieListResponse

    //  Endpoints para a tela de detalhes
    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String
    ): MovieDto

    @GET("movie/{movie_id}/similar")
    suspend fun getSimilarMovies(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String
    ): MovieListResponse

    @GET("movie/{movie_id}/reviews")
    suspend fun getMovieReviews(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String
    ): ReviewResponse
}