package com.example.android.mininetflix

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.android.mininetflix.databinding.ActivityMainBinding
import com.example.android.mininetflix.overview.MoviePosterAdapter
import com.example.android.mininetflix.overview.OverviewViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val viewModel: OverviewViewModel by lazy {
        ViewModelProvider(this)[OverviewViewModel::class.java]
    }

    private val posterAdapter = MoviePosterAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate with View Binding, then show its root view
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Connect the grid to its adapter
        binding.photosGrid.adapter = posterAdapter

        // Observe the movie list and hand it to the adapter
        viewModel.movies.observe(this) { movies ->
            posterAdapter.submitList(movies)
        }

        // Loading / error message (from Sprint 2)
        viewModel.statusMessage.observe(this) { message ->
            binding.statusText.text = message
        }

        // TODO 1 — drive the spinner + error icon visibility from status.
        //   👉 Reference: student-guides/Phase4-Loading-Error-UI.html — Step 3.
        //
        //   Observe viewModel.status and toggle visibility:
        //     - LOADING → show binding.loadingSpinner, hide binding.errorImage
        //     - ERROR   → hide binding.loadingSpinner, show binding.errorImage
        //     - DONE    → hide BOTH (the grid will fill the screen)
        //
        //   Example shape:
        //     viewModel.status.observe(this) { status ->
        //         binding.loadingSpinner.visibility =
        //             if (status == TmdbApiStatus.LOADING) View.VISIBLE else View.GONE
        //         binding.errorImage.visibility =
        //             if (status == TmdbApiStatus.ERROR) View.VISIBLE else View.GONE
        //     }
        //
        //   When you type View and TmdbApiStatus, press Alt+Enter to auto-import:
        //     - android.view.View
        //     - com.example.android.mininetflix.overview.TmdbApiStatus
    }
}
