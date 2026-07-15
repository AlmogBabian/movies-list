package com.example.movies_list.ui
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movies_list.databinding.HomeScreenBinding
import com.example.movies_list.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeScreenFragment: Fragment() {

    private var _binding: HomeScreenBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemsViewModel by activityViewModels()
    private val viewModelLocation: MainActivityVM by activityViewModels()

    private lateinit var adapter: HomeMovieAdapter


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ):
            View {
        _binding = HomeScreenBinding.inflate(inflater, container, false)

        return binding.root
    }



    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = HomeMovieAdapter { selectedMovie ->
            viewModel.setMovieItem(selectedMovie)
            findNavController().navigate(
                R.id.action_homeScreenFragment_to_movieShowFragment
            )
        }


        binding.recycler.layoutManager =
            LinearLayoutManager(requireContext())

        binding.recycler.adapter = adapter

        viewModel.localMovies.observe(viewLifecycleOwner) { movies ->
            adapter.updateMovies(movies.take(3))

        }



        binding.recycler.layoutManager = LinearLayoutManager(requireContext())

        binding.catalogButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeScreenFragment_to_catalogFragment)
        }

        binding.profileButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeScreenFragment_to_profileFragment)
        }

        binding.moviesButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeScreenFragment_to_moviesListFragment)
        }

        binding.cinema.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle(getString(R.string.dialogTitle))
                .setMessage(getString(R.string.dialogMessage))
                .setPositiveButton(getString(R.string.positiviAnswer)) { _, _ ->
                    openMapsSearch(getString(R.string.query))
                }
                .setNegativeButton(getString(R.string.negativeAnswer), null)
                .show()
        }


        }

    private fun openMapsSearch(query: String){
        val currentLocation = viewModelLocation.location.value
        if (currentLocation != null) {
            val uriString = "geo:0,0?q=$query"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uriString))

            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(),
                    getString(R.string.toastMessage), Toast.LENGTH_SHORT).show()
            }
        } else {
                AlertDialog.Builder(requireContext())
                    .setTitle(getString(R.string.dialogTitle2))
                    .setMessage(getString(R.string.dialogMessage2))
                    .setPositiveButton(getString(R.string.positiveAnswer)) { _, _ ->
                        (requireActivity() as MainActivity).showManualInputDialog()
                    }
                    .setNegativeButton(R.string.negativeAnswer, null)
                    .show()
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    }



