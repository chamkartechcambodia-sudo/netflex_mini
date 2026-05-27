package com.example.android.mininetflix

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.android.mininetflix.databinding.ActivityMainBinding
import com.example.android.mininetflix.overview.OverviewViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val viewModel: OverviewViewModel by lazy {
        ViewModelProvider(this)[OverviewViewModel::class.java]
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate with View Binding, then show its root view
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Loading / error message
        viewModel.statusMessage.observe(this) { message ->
            binding.statusText.text = message
        }
        // The list of titles (temporary text — replaced by the poster grid in the next step)
        viewModel.moviesText.observe(this) { titles ->
            binding.titlesText.text = titles
        }
    }
}