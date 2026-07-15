package com.example.movies_list.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.movies_list.databinding.ProfileBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue
import com.example.movies_list.R

@AndroidEntryPoint
class ProfileFragment : Fragment() { // יצירת Hilt באופן אוטומטי

    private val viewModel: ProfileViewModel by viewModels()
    private var _binding: ProfileBinding? = null
    private val binding get() = _binding!!

    private var isEditing = false
    private var selectedImageUri: String? = null

    val Launcher: ActivityResultLauncher<Array<String>> = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@registerForActivityResult
        Glide.with(this)
            .load(uri)
            .placeholder(R.drawable.ic_launcher_foreground)
            .circleCrop()
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.popcornpal_image)
            .into(binding.profileImage)
        requireActivity().contentResolver.takePersistableUriPermission(
            uri,
            Intent.FLAG_GRANT_READ_URI_PERMISSION // שמירה קבועה של התמונה בכל טעינה חדשה
        )

        selectedImageUri = uri.toString()
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewModel.existProfile.observe(viewLifecycleOwner) { profile ->
            if (profile != null) {
                binding.hint1.visibility = View.GONE
                binding.hint2.visibility = View.GONE
                binding.hint3.visibility = View.GONE
                binding.userName.visibility = View.VISIBLE
                binding.bio.visibility = View.VISIBLE
                binding.genre?.visibility = View.VISIBLE
                binding.profileImage.visibility = View.VISIBLE
                binding.userName.text = getString(R.string.profile_username, profile.userName ?: "No name")
                binding.bio.text = getString(R.string.profile_bio, profile.bio ?: "")
                binding.genre?.text = getString(R.string.profile_genre, profile.genre ?: "")

                if (!profile.photo.isNullOrEmpty()) {
                    Glide.with(this)
                        .load(profile.photo)
                        .circleCrop()
                        .into(binding.profileImage)
                    selectedImageUri = profile.photo
                }
                if (!isEditing) {
                    binding.button1.visibility = View.GONE
                    binding.button2.visibility = View.VISIBLE
                }


                binding.button2.setOnClickListener {
                    isEditing = true
                    binding.userName.visibility = View.GONE
                    binding.bio.visibility = View.GONE
                    binding.genre?.visibility = View.GONE
                    binding.button2.visibility = View.GONE

                    binding.hint1.setText(profile.userName)
                    binding.hint2.setText(profile.bio ?: "")
                    binding.hint3.setText(profile.genre ?: "")

                    binding.hint1.visibility = View.VISIBLE
                    binding.hint2.visibility = View.VISIBLE
                    binding.hint3.visibility = View.VISIBLE
                    binding.profileImage.setOnClickListener {
                        Launcher.launch(arrayOf("image/*"))
                    }
                    binding.button1.visibility = View.VISIBLE
                }
            } else {
                isEditing = true
                binding.hint1.visibility = View.VISIBLE
                binding.hint2.visibility = View.VISIBLE
                binding.button2.visibility = View.GONE
                binding.userName.visibility = View.GONE
                binding.bio.visibility = View.GONE
                binding.genre?.visibility = View.GONE
                binding.profileImage.visibility = View.VISIBLE
                binding.profileImage.setOnClickListener {
                    if (isEditing) {
                        Launcher.launch(arrayOf("image/*"))
                    }
                }
            }

        }
        binding.button1.setOnClickListener {
            val userName = binding.hint1.text.toString().trim()
            val bio = binding.hint2.text?.toString()?.trim()
            val genre = binding.hint3.text.toString().trim()
            val photo = selectedImageUri
            if (userName.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.toast_message), Toast.LENGTH_SHORT
                ).show()
            } else {
                viewModel.saveProfile(userName, bio, genre,photo)
                isEditing = false
                findNavController().navigateUp()
            }

        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

