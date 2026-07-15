package com.example.movies_list.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movies_list.R
import com.example.movies_list.databinding.FragmentMoviesListBinding
import com.example.movies_list.data.models.Movie
import dagger.hilt.android.AndroidEntryPoint
import com.google.android.material.dialog.MaterialAlertDialogBuilder

@AndroidEntryPoint
class MoviesListFragment : Fragment() {

    private var _binding: FragmentMoviesListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemsViewModel by activityViewModels()
    private lateinit var adapter: MovieItemAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoviesListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MovieItemAdapter(
            emptyList(),
            object : MovieItemAdapter.MovieItemListener {

                override fun onItemClick(item: Movie) {
                    viewModel.setMovieItem(item)
                    findNavController().navigate(
                        R.id.action_moviesListFragment_to_movieShowFragment
                    )
                }

                override fun onItemLongClick(item: Movie) {
                    val builder = MaterialAlertDialogBuilder(requireContext())
                    builder
                        .setTitle(getString(R.string.dialog_title))
                        .setMessage(getString(R.string.dialog_message))
                        .setPositiveButton(getString(R.string.answer1)) { dialog, which ->
                            viewModel.deleteItem(item)
                            dialog.dismiss()
                        }
                        .setNegativeButton(getString(R.string.answer2)) { dialog, which ->
                            dialog.dismiss()
                        }
                        .show()
                }

                override fun onItemEdit(item: Movie) {
                    val bundle = Bundle().apply {
                        putInt(getString(R.string.info1), item.id)
                        putString(getString(R.string.info2), item.title)
                        putString(getString(R.string.info3), item.overview)
                        putString(getString(R.string.info4), item.releaseYear ?: "")
                        putDouble(getString(R.string.info5), item.rating ?: 0.0)
                        putString(getString(R.string.info6), item.image ?: "")
                    }
                    findNavController().navigate(
                        R.id.action_moviesListFragment_to_addMovieItemFragment,
                        bundle
                    )
                }
            }
        )

        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        viewModel.localMovies.observe(viewLifecycleOwner) {
        adapter.movieItems = it
            adapter.notifyDataSetChanged()
        }

        binding.addButton.setOnClickListener {
            findNavController().navigate(R.id.action_moviesListFragment_to_addMovieItemFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}