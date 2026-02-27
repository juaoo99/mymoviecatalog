package com.example.mymoviecatalog.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mymoviecatalog.data.model.MovieDto
import com.example.mymoviecatalog.databinding.ItemMovieBinding

class MovieAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<MovieDto, MovieAdapter.MovieViewHolder>(DiffCallback) {

    inner class MovieViewHolder(private val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: MovieDto) {
            binding.tvMovieTitle.text = movie.title

            // Configura o clique no item
            binding.root.setOnClickListener {
                onItemClick(movie.id)
            }

            // Carregamento da imagem com Glide
            val posterUrl = "https://image.tmdb.org/t/p/w500${movie.posterPath}"
            Glide.with(binding.ivMoviePoster.context)
                .load(posterUrl)
                .into(binding.ivMoviePoster)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<MovieDto>() {
        override fun areItemsTheSame(oldItem: MovieDto, newItem: MovieDto) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: MovieDto, newItem: MovieDto) = oldItem == newItem
    }
}