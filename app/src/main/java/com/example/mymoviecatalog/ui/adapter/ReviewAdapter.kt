package com.example.mymoviecatalog.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mymoviecatalog.data.model.ReviewDto
import com.example.mymoviecatalog.databinding.ItemReviewBinding

class ReviewAdapter : ListAdapter<ReviewDto, ReviewAdapter.ReviewViewHolder>(DiffCallback) {

    inner class ReviewViewHolder(private val binding: ItemReviewBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(review: ReviewDto, isLast: Boolean) {
            // Preenche o nome do autor e o texto do comentário
            binding.tvAuthor.text = review.author
            binding.tvContent.text = review.content

            binding.divider.visibility = if (isLast) View.GONE else View.VISIBLE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemReviewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ReviewViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        // Passa o item atual e verifica se ele é o último da lista
        holder.bind(getItem(position), position == itemCount - 1)
    }

    companion object DiffCallback : DiffUtil.ItemCallback<ReviewDto>() {
        override fun areItemsTheSame(oldItem: ReviewDto, newItem: ReviewDto): Boolean {
            return oldItem.author == newItem.author
        }

        override fun areContentsTheSame(oldItem: ReviewDto, newItem: ReviewDto): Boolean {
            return oldItem == newItem
        }
    }
}