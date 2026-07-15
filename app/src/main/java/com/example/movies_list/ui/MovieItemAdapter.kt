package com.example.movies_list.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movies_list.R
import com.example.movies_list.data.models.Movie
import com.example.movies_list.databinding.ItemLayoutBinding
import com.example.movies_list.utils.Constants

class MovieItemAdapter(
    var movieItems: List<Movie>,
    private val callback: MovieItemListener
) : RecyclerView.Adapter<MovieItemAdapter.ItemViewHolder>() {

    interface MovieItemListener {
        fun onItemClick(item: Movie)
        fun onItemLongClick(item: Movie)
        fun onItemEdit(item: Movie)
    }

    inner class ItemViewHolder(private val binding: ItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movieItem: Movie) {
            binding.mainTitle.text = movieItem.title
            binding.overview.text = movieItem.overview

            val ratingValue = movieItem.rating ?: 0.0
            binding.rating.text = binding.root.context.getString(R.string.movie_rating, ratingValue)

            Glide.with(binding.root)
                .load(Constants.buildImageUrl(movieItem.image))
                .circleCrop()
                .into(binding.itemImage)

            binding.root.setOnClickListener { callback.onItemClick(movieItem) }

            binding.editBtn.setOnClickListener {
                callback.onItemEdit(movieItem)
            }

            binding.root.setOnLongClickListener {
                callback.onItemLongClick(movieItem)
                true
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ItemViewHolder(
        ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) =
        holder.bind(movieItems[position])

    override fun getItemCount() = movieItems.size
}
