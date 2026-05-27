package com.example.android.mininetflix

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.android.mininetflix.databinding.ActivityMainBinding
import com.example.android.mininetflix.overview.OverviewViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val viewModel: OverviewViewModel by lazy {
        ViewModelProvider(this)[OverviewViewModel::class.java]
    }

    // TODO 2 — declare the adapter at class scope:
    //   👉 Do this AFTER TODO 1. Reference: student-guides/Phase3-Poster-Grid.html — Step 4.
    //
    //     private val posterAdapter = MoviePosterAdapter()
    //
    //   When you type MoviePosterAdapter, press Alt+Enter to auto-import it
    //   (the import line will be added at the top of this file).

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate with View Binding, then show its root view
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // TODO 3 — wire the grid and observe the movie list.
        //   👉 Do this LAST. Reference: student-guides/Phase3-Poster-Grid.html — Step 4.
        //
        //   1. Hand `posterAdapter` to the RecyclerView:
        //        binding.photosGrid.adapter = posterAdapter
        //
        //   2. Observe `viewModel.movies` and submit the new list to the
        //      adapter each time it changes:
        //        viewModel.movies.observe(this) { movies ->
        //            posterAdapter.submitList(movies)
        //        }

        // Loading / error message (from Sprint 2 — keep this)
        viewModel.statusMessage.observe(this) { message ->
            binding.statusText.text = message
        }
    }
}
