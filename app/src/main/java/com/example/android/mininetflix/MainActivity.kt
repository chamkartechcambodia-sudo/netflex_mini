package com.example.android.mininetflix

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.android.mininetflix.databinding.ActivityMainBinding
import com.example.android.mininetflix.overview.OverviewViewModel
// TODO (Sprint 3, Step 4) — add this import once you create the adapter:
//   import com.example.android.mininetflix.overview.MoviePosterAdapter

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val viewModel: OverviewViewModel by lazy {
        ViewModelProvider(this)[OverviewViewModel::class.java]
    }

    // TODO (Sprint 3, Step 4) — declare the adapter at class scope:
    //   private val posterAdapter = MoviePosterAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate with View Binding, then show its root view
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // TODO (Sprint 3, Step 4) — wire the grid and observe the movie list.
        //
        //   1. Hand `posterAdapter` to the RecyclerView:
        //        binding.photosGrid.adapter = posterAdapter
        //
        //   2. Observe `viewModel.movies` and submit the new list to the
        //      adapter each time it changes:
        //        viewModel.movies.observe(this) { movies ->
        //            posterAdapter.submitList(movies)
        //        }
        //
        //   📖 Reference: student-guides/Phase3-Poster-Grid.html — Step 4.

        // Loading / error message (from Sprint 2 — keep this)
        viewModel.statusMessage.observe(this) { message ->
            binding.statusText.text = message
        }
    }
}
