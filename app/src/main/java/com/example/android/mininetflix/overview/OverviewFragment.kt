package com.example.android.mininetflix.overview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.android.mininetflix.databinding.FragmentOverviewBinding

// Sprint 5 — extracted from MainActivity into a Fragment so the Activity can
// host a NavGraph. Holds the grid + status overlay; tap a poster to navigate
// to DetailFragment, passing the Movie via SafeArgs.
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

        val adapter = MoviePosterAdapter { movie ->
            // TODO 1 — navigate to DetailFragment, passing the tapped movie.
            //   👉 Reference: student-guides/Phase5-Detail-Screen.html — Step 4.
            //
            //   Use SafeArgs (generated from nav_graph.xml) to build a type-safe
            //   action with the Movie as its argument, then findNavController()
            //   to perform the navigation:
            //
            //     findNavController().navigate(
            //         OverviewFragmentDirections
            //             .actionOverviewFragmentToDetailFragment(movie)
            //     )
            //
            //   If OverviewFragmentDirections is unresolved, do Build → Make
            //   Project. SafeArgs generates it from the nav graph at compile time.
        }
        binding.photosGrid.adapter = adapter

        viewModel.movies.observe(viewLifecycleOwner) { movies ->
            adapter.submitList(movies)
        }
        viewModel.statusMessage.observe(viewLifecycleOwner) { message ->
            binding.statusText.text = message
        }
        viewModel.status.observe(viewLifecycleOwner) { status ->
            binding.loadingSpinner.visibility =
                if (status == TmdbApiStatus.LOADING) View.VISIBLE else View.GONE
            binding.errorImage.visibility =
                if (status == TmdbApiStatus.ERROR) View.VISIBLE else View.GONE
        }
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
