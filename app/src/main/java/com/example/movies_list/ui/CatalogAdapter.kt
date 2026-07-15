package com.example.movies_list.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.movies_list.data.models.Movie
import com.example.movies_list.databinding.ItemCatalogMovieBinding
import com.example.movies_list.utils.Constants

class CatalogAdapter(
    private var items: List<Movie>,
    private val onItemClick: (Movie) -> Unit
) : RecyclerView.Adapter<CatalogAdapter.VH>() {

    fun submitList(newItems: List<Movie>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class VH(private val binding: ItemCatalogMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Movie) {
            binding.titleText.text = item.title
            binding.year?.text = item.releaseYear
            val fullImageUrl = "${Constants.IMAGE_BASE_URL}${item.image}"
            com.bumptech.glide.Glide.with(binding.root.context)
                .load(fullImageUrl)
                .centerCrop()
                .placeholder(android.R.drawable.progress_horizontal)
                .into(binding.poster!!)
            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemCatalogMovieBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
