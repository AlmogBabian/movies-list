package com.example.movies_list.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.movies_list.databinding.FragmentCatalogBinding
import androidx.navigation.fragment.findNavController
import androidx.core.os.bundleOf
import com.example.movies_list.R
import androidx.fragment.app.activityViewModels
import com.example.movies_list.data.models.Movie
import com.example.movies_list.utils.Loading
import com.example.movies_list.utils.Error
import com.example.movies_list.utils.Success
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class CatalogFragment : Fragment() {

    private val viewModel: ItemsViewModel by activityViewModels()
    private lateinit var adapter: CatalogAdapter
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    private var currentMovies: List<Movie> = emptyList()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)

        adapter = CatalogAdapter(emptyList()) { selectedMovie ->
            viewModel.setSelectedCatalogMovie(selectedMovie)

            findNavController().navigate(
                R.id.action_catalogFragment_to_movieShowFragment,
                bundleOf(getString(R.string.info) to true)
            )
        }

        binding.catalogRecycler.adapter = adapter
        binding.catalogRecycler.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())

        viewModel.popularMovies.observe(viewLifecycleOwner) { res ->

            when (val status = res.status) {

                is Success -> {
                    binding.progressBar.visibility = View.GONE
                    currentMovies = status.data ?: emptyList()
                    adapter.submitList(currentMovies)

                    binding.emptyText.visibility =
                        if (currentMovies.isEmpty()) View.VISIBLE else View.GONE
                }

                is Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.emptyText.visibility = View.VISIBLE
                }

                is Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.emptyText.visibility = View.GONE
                }
            }
        }


        binding.searchView.setOnQueryTextListener(object :
            androidx.appcompat.widget.SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?) = false

            override fun onQueryTextChange(newText: String?): Boolean {
                val q = newText.orEmpty().trim()

                if (q.isNotEmpty()) {
                    viewModel.searchMovies(q)
                } else {
                    adapter.submitList(currentMovies)
                    binding.emptyText.visibility =
                        if (currentMovies.isEmpty()) View.VISIBLE else View.GONE
                }

                return true
            }
        })

        binding.searchView.setOnCloseListener {
            adapter.submitList(currentMovies)
            binding.emptyText.visibility =
                if (currentMovies.isEmpty()) View.VISIBLE else View.GONE
            false
        }


        viewModel.searchResults.observe(viewLifecycleOwner) { res ->
            when (val status = res.status) {

                is Success -> {
                    val movies = status.data ?: emptyList()
                    adapter.submitList(movies)
                    binding.emptyText.visibility =
                        if (movies.isEmpty()) View.VISIBLE else View.GONE
                }

                is Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }

                is Error -> {
                    binding.emptyText.visibility = View.VISIBLE
                }
            }
        }


        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
