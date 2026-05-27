package com.example.android.mininetflix.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.android.mininetflix.databinding.FragmentDetailBinding

// Sprint 5 — Detail screen.
// Receives the selected Movie via SafeArgs (the nav graph declares it as a
// <argument> on this destination). Fills the hero + meta + overview views.
class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    // SafeArgs generates DetailFragmentArgs from <argument name="selectedMovie">
    // in nav_graph.xml. If you see a red squiggle here, Build → Make Project.
    private val args: DetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)

        // TODO 2 — read the movie from SafeArgs and populate every view.
        //   👉 Reference: student-guides/Phase5-Detail-Screen.html — Step 3c.
        //
        //   1. Read the movie:
        //        val movie = args.selectedMovie
        //
        //   2. Bind the simple fields:
        //        binding.detailTitle.text    = movie.title
        //        binding.detailRating.text   = "★ %.1f".format(movie.voteAverage)
        //        binding.detailOverview.text = movie.overview
        //
        //   3. Show only the year (first 4 chars of "2026-04-15"); hide the
        //      bullet dot if there is no date:
        //        val year = movie.releaseDate?.take(4)
        //        binding.detailRelease.text   = year ?: ""
        //        binding.detailDot.visibility =
        //            if (year.isNullOrBlank()) View.GONE else View.VISIBLE
        //
        //   4. Prefer the wide backdrop; fall back to the poster. Load via Glide:
        //        val imagePath = movie.backdropPath ?: movie.posterPath
        //        if (imagePath != null) {
        //            Glide.with(binding.detailImage.context)
        //                .load("https://image.tmdb.org/t/p/w780$imagePath")
        //                .into(binding.detailImage)
        //        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
