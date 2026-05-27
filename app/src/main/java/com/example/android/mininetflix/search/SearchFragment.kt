package com.example.android.mininetflix.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.android.mininetflix.databinding.FragmentSearchBinding
import com.example.android.mininetflix.network.Movie
import com.example.android.mininetflix.overview.MoviePosterAdapter
import com.example.android.mininetflix.overview.TmdbApiStatus

// Sprint 8 — Search screen.
// EditText drives SearchViewModel.onQueryChanged() (debounced inside the VM).
// Results render in a 3-column grid that re-uses MoviePosterAdapter (now its
// 5th place: 4 Home rows + this grid).
class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by lazy {
        ViewModelProvider(this)[SearchViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)

        val adapter = MoviePosterAdapter { movie -> openDetail(movie) }
        binding.searchResults.adapter = adapter

        binding.searchInput.doOnTextChanged { text, _, _, _ ->
            viewModel.onQueryChanged(text?.toString().orEmpty())
        }
        viewModel.results.observe(viewLifecycleOwner) { movies ->
            adapter.submitList(movies)
        }

        // Status text + spinner (driven by the same VM status).
        viewModel.statusMessage.observe(viewLifecycleOwner) { message ->
            binding.searchStatus.text = message
        }
        viewModel.status.observe(viewLifecycleOwner) { status ->
            binding.searchSpinner.visibility =
                if (status == TmdbApiStatus.LOADING) View.VISIBLE else View.GONE
        }

        return binding.root
    }

    private fun openDetail(movie: Movie) {
        findNavController().navigate(
            SearchFragmentDirections.actionSearchFragmentToDetailFragment(movie)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
