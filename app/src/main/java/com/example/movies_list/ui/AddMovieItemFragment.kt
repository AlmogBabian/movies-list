package com.example.movies_list.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.movies_list.R
import java.util.Calendar
import com.example.movies_list.data.models.Movie
import com.example.movies_list.databinding.AddMovieItemLayoutBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddMovieItemFragment : Fragment() {

    private var _binding: AddMovieItemLayoutBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ItemsViewModel by activityViewModels()

    private var editingMovieId: Int? = null
    private var isEditMode = false

    private var imageUri: Uri? = null
    private var originalImageUri: String? = null

    private val imageLauncher: ActivityResultLauncher<Array<String>> =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri == null) return@registerForActivityResult
            binding.image.setImageURI(uri)
            requireActivity().contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            imageUri = uri
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AddMovieItemLayoutBinding.inflate(inflater, container, false)

        binding.askingforpic.setOnClickListener {
            imageLauncher.launch(arrayOf("image/*"))
        }

        binding.saveButton.setOnClickListener {
            val title = binding.movieTitle.text.toString().trim()
            val overview = binding.overview.text.toString().trim()
            val year = binding.releaseYear.text.toString().trim()
            val ratingStr = binding.rating.text.toString().trim()

            val currentYear = Calendar.getInstance().get(Calendar.YEAR)
            val yearInt = year.toIntOrNull()
            val ratingVal = ratingStr.toDoubleOrNull()

            val yearOk = yearInt != null && yearInt in 1888..currentYear
            val ratingOk = ratingVal != null && ratingVal in 0.0..10.0

            if (title.isEmpty() || overview.isEmpty() || !yearOk || !ratingOk) {
                Toast.makeText(requireContext(), getString(R.string.toast_message), Toast.LENGTH_SHORT).show()
            } else {
                saveMovie()
            }
        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = arguments ?: return

        if (args.containsKey(getString(R.string.info1))) {
            isEditMode = true
            editingMovieId = args.getInt(getString(R.string.info1))

            binding.movieTitle.setText(args.getString(getString(R.string.info2)).orEmpty())
            binding.overview.setText(args.getString(getString(R.string.info3)).orEmpty())
            val fullDate = args.getString(getString(R.string.info4)).orEmpty()
            val yearOnly = fullDate.take(4)
            binding.releaseYear.setText(yearOnly)
            binding.rating.setText(args.getDouble(getString(R.string.info5), 0.0).toString())

            originalImageUri = args.getString(getString(R.string.info6)).orEmpty()
            if (!originalImageUri.isNullOrBlank()) {
                val uri = Uri.parse(originalImageUri)
                imageUri = uri
                Glide.with(this).load(uri).centerCrop().into(binding.image)
            }
        }
    }

    private fun saveMovie() {
        val movie = Movie(
            id = editingMovieId ?: 0,
            title = binding.movieTitle.text.toString().trim(),
            overview = binding.overview.text.toString().trim(),
            image = (imageUri?.toString() ?: originalImageUri).takeIf { !it.isNullOrBlank() },
            releaseYear = binding.releaseYear.text.toString().trim(),
            rating = binding.rating.text.toString().trim().toDoubleOrNull() ?: 0.0,
            category = getString(R.string.category_option) // "Custom"
        )

        if (isEditMode) viewModel.updateItem(movie) else viewModel.addItem(movie)

        Toast.makeText(requireContext(), if (isEditMode) "Updated ✅" else "Saved ✅", Toast.LENGTH_SHORT).show()
        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
