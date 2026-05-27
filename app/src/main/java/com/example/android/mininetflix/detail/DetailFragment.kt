package com.example.android.mininetflix.detail

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.android.mininetflix.databinding.FragmentDetailBinding

// Sprint 5 received the Movie via SafeArgs and populated the views.
// Sprint 6 adds:
//   - a Play Trailer button driven by DetailViewModel.trailerKey
//   - a Share action that opens the system chooser with a TMDB link
//   - a My List placeholder Toast (real Room wiring lands in Sprint 9)
class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val args: DetailFragmentArgs by navArgs()

    private val viewModel: DetailViewModel by lazy {
        ViewModelProvider(this)[DetailViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        val movie = args.selectedMovie

        // Hero + title + meta (carried over from Sprint 5, retargeted to the
        // Sprint 6 layout: no overlaid title, just the views below the hero).
        binding.detailTitle.text = movie.title
        binding.detailRating.text = "★ %.1f".format(movie.voteAverage)
        binding.detailOverview.text = movie.overview

        val year = movie.releaseDate?.take(4)
        binding.detailRelease.text = year ?: ""
        binding.detailDot.visibility = if (year.isNullOrBlank()) View.GONE else View.VISIBLE

        val imagePath = movie.backdropPath ?: movie.posterPath
        if (imagePath != null) {
            Glide.with(binding.detailImage.context)
                .load("https://image.tmdb.org/t/p/w780$imagePath")
                .into(binding.detailImage)
        }

        // Sprint 6 — fetch the trailer key for this movie.
        viewModel.loadTrailer(movie.id)
        viewModel.trailerKey.observe(viewLifecycleOwner) { key ->
            // Show the big red button only when we actually have a trailer.
            binding.playTrailerButton.visibility = if (key != null) View.VISIBLE else View.GONE
        }

        // Tap target shared by the play overlay on the hero AND the Play Trailer button:
        // both open YouTube via an Intent.
        val openTrailer = View.OnClickListener {
            val key = viewModel.trailerKey.value ?: return@OnClickListener
            // TODO 2 — open the YouTube trailer with an Intent.
            //   👉 Reference: student-guides/Sprint6-Play-Trailer.html — Step 5.
            //
            //   Build a watch URL using the trailer key and fire an
            //   Intent.ACTION_VIEW. Android will pick the YouTube app if
            //   installed, otherwise the browser:
            //
            //     val url = "https://www.youtube.com/watch?v=$key"
            //     startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
        }
        binding.heroContainer.setOnClickListener(openTrailer)
        binding.playTrailerButton.setOnClickListener(openTrailer)

        // Share button — open the system share sheet with a TMDB link.
        binding.shareButton.setOnClickListener {
            // TODO 3 — share the movie via Intent.ACTION_SEND.
            //   👉 Reference: student-guides/Sprint6-Play-Trailer.html — Step 6.
            //
            //   Build a text/plain Intent with a TMDB URL for this movie, then
            //   wrap it in createChooser so the user picks the target app:
            //
            //     val share = Intent(Intent.ACTION_SEND).apply {
            //         type = "text/plain"
            //         putExtra(
            //             Intent.EXTRA_TEXT,
            //             "Check out ${movie.title}: " +
            //             "https://www.themoviedb.org/movie/${movie.id}"
            //         )
            //     }
            //     startActivity(Intent.createChooser(share, "Share movie"))
        }

        // My List — placeholder Toast for now. Sprint 9 swaps this for Room.
        binding.myListButton.setOnClickListener {
            Toast.makeText(requireContext(), "My List coming in Sprint 9", Toast.LENGTH_SHORT).show()
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
