package com.example.movies_list.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.movies_list.R
import com.example.movies_list.data.models.Movie
import com.example.movies_list.databinding.MovieShowLayoutBinding
import com.example.movies_list.utils.Constants
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MovieShowFragment : Fragment() {

    private var _binding: MovieShowLayoutBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ItemsViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = MovieShowLayoutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val fromCatalog = arguments?.getBoolean(getString(R.string.key)) ?: false

        fun bindMovie(movie: Movie) {
            val year = Constants.yearFromReleaseDate(movie.releaseYear)
            binding.title.text = getString(R.string.movie_title, movie.title, year)
            binding.description.text = movie.overview

            val ratingValue = movie.rating ?: 0.0
            binding.rating.text = getString(R.string.rating, ratingValue)

            Glide.with(binding.root)
                .load(Constants.buildImageUrl(movie.image))
                .into(binding.image)
        }

        if (fromCatalog) {
            viewModel.selectedCatalogMovie.observe(viewLifecycleOwner) { bindMovie(it) }
        } else {
            viewModel.currentItem.observe(viewLifecycleOwner) { bindMovie(it) }
        }

        binding.saveButton.visibility = if (fromCatalog) View.VISIBLE else View.GONE

        binding.saveButton.setOnClickListener {
            val catalogMovie = viewModel.selectedCatalogMovie.value ?: return@setOnClickListener
            val movieItem = catalogMovie.copy(category = getString(R.string.category1))
            viewModel.addItem(movieItem)
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
