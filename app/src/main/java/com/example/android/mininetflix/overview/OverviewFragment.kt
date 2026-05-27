package com.example.android.mininetflix.overview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.android.mininetflix.databinding.FragmentOverviewBinding
import com.example.android.mininetflix.network.Movie

// Sprint 7 — Netflix-style Home Fragment.
// Drives the hero (from `featured`) and 4 horizontal RecyclerView rows
// (popular / top-rated / now-playing / upcoming) — all from one
// MoviePosterAdapter class reused 4 times.
class OverviewFragment : Fragment() {

    private var _binding: FragmentOverviewBinding? = null
    private val binding get() = _binding!!

    private val viewModel: OverviewViewModel by lazy {
        ViewModelProvider(this)[OverviewViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOverviewBinding.inflate(inflater, container, false)

        // Hero — backdrop + title + tap navigates to Detail.
        viewModel.featured.observe(viewLifecycleOwner) { movie ->
            if (movie != null) {
                binding.heroTitle.text = movie.title
                val path = movie.backdropPath ?: movie.posterPath
                if (path != null) {
                    Glide.with(binding.heroImage.context)
                        .load("https://image.tmdb.org/t/p/w780$path")
                        .into(binding.heroImage)
                }
                binding.heroContainer.setOnClickListener { openDetail(movie) }
            }
        }

        setupRow(binding.popularRow,    viewModel.popular)
        setupRow(binding.topRatedRow,   viewModel.topRated)
        setupRow(binding.nowPlayingRow, viewModel.nowPlaying)
        setupRow(binding.upcomingRow,   viewModel.upcoming)

        // Sprint 8 — search icon on the hero opens SearchFragment.
        binding.searchButton.setOnClickListener {
            findNavController().navigate(
                OverviewFragmentDirections.actionOverviewFragmentToSearchFragment()
            )
        }

        // Sprint 9 — heart icon on the hero opens My List.
        binding.mylistButton.setOnClickListener {
            findNavController().navigate(
                OverviewFragmentDirections.actionOverviewFragmentToMyListFragment()
            )
        }

        // Status overlay — hide the scrollable content while loading/error so
        // the half-rendered hero doesn't flash through.
        viewModel.status.observe(viewLifecycleOwner) { status ->
            val isDone = status == TmdbApiStatus.DONE
            binding.homeScroll.visibility = if (isDone) View.VISIBLE else View.GONE
            binding.statusContainer.visibility = if (isDone) View.GONE else View.VISIBLE
            binding.loadingSpinner.visibility =
                if (status == TmdbApiStatus.LOADING) View.VISIBLE else View.GONE
            binding.errorImage.visibility =
                if (status == TmdbApiStatus.ERROR) View.VISIBLE else View.GONE
        }
        viewModel.statusMessage.observe(viewLifecycleOwner) { message ->
            binding.statusText.text = message
        }

        return binding.root
    }

    // Helper used by TODO 2: install a horizontal layout manager + a fresh
    // adapter that opens Detail on tap, then push items in as they arrive.
    private fun setupRow(recyclerView: RecyclerView, source: LiveData<List<Movie>>) {
        val adapter = MoviePosterAdapter { movie -> openDetail(movie) }
        recyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerView.adapter = adapter
        source.observe(viewLifecycleOwner) { movies -> adapter.submitList(movies) }
    }

    private fun openDetail(movie: Movie) {
        findNavController().navigate(
            OverviewFragmentDirections.actionOverviewFragmentToDetailFragment(movie)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
