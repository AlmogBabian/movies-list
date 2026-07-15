package com.example.movies_list.ui
import android.os.Bundle
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.example.movies_list.R
import com.example.movies_list.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import android.content.pm.PackageManager
import android.Manifest
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import com.example.movies_list.databinding.ManualLocationBinding


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: MainActivityVM by viewModels()
    private  lateinit var binding: ActivityMainBinding

    private val locationRequestLauncher: ActivityResultLauncher<String> =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            if (it) {
                getLocation()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
                as NavHostFragment
        val navController = navHostFragment.navController
        val appBarConfiguration = AppBarConfiguration(navController.graph)
        binding.toolbar?.setupWithNavController(navController, appBarConfiguration)
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED){
            getLocation()
        }
        else{
            locationRequestLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)

        }


    }
    private fun getLocation() {
        viewModel.location.observe(this){
        }
    }

    fun showManualInputDialog() {

        val dialogBinding = ManualLocationBinding.inflate(layoutInflater)
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.dialogTitle3))
            .setView(dialogBinding.root)
            .setPositiveButton(getString(R.string.message)) { _, _ ->
                val cityInput = dialogBinding.cityInput.text.toString()

                if (cityInput.isNotEmpty()) {
                    val uriString = "geo:0,0?q=cinema in ${Uri.encode(cityInput)}"
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uriString))
                    try {
                        startActivity(intent)
                    } catch (e: Exception) {
                        Toast.makeText(this, getString(R.string.errorMessage), Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()

    }


}


