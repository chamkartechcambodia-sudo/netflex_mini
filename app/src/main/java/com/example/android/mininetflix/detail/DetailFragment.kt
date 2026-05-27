package com.example.android.mininetflix.detail

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.android.mininetflix.R
import com.example.android.mininetflix.databinding.FragmentDetailBinding
import com.example.android.mininetflix.mylist.data.AppDatabase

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
            val url = "https://www.youtube.com/watch?v=$key"
            startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
        }
        binding.heroContainer.setOnClickListener(openTrailer)
        binding.playTrailerButton.setOnClickListener(openTrailer)

        // Share button — open the system share sheet with a TMDB link.
        binding.shareButton.setOnClickListener {
            val share = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Check out ${movie.title}: " +
                        "https://www.themoviedb.org/movie/${movie.id}"
                )
            }
            startActivity(Intent.createChooser(share, "Share movie"))
        }

        // Sprint 9 — heart toggle backed by Room.
        val dao = AppDatabase.getInstance(requireContext()).favoriteDao()
        viewModel.checkFavorite(dao, movie.id)
        viewModel.isFavorite.observe(viewLifecycleOwner) { isFav ->
            val iconRes = if (isFav) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline
            binding.myListIcon.setImageResource(iconRes)
        }
        binding.myListButton.setOnClickListener {
            // TODO 2 — bounce the heart icon (scale up then back) BEFORE the toggle.
            //   👉 Reference: student-guides/Sprint10-Animations.html — Step 4.
            //
            //   Use ViewPropertyAnimator (view.animate()) to scale the
            //   ImageView up 1.3× over 100ms, then in withEndAction scale
            //   back to 1× over another 100ms. Total 200ms of feedback
            //   that runs IN PARALLEL with the DB toggle below — so the
            //   user sees the tap register instantly.
            //
            //   Example shape:
            //     binding.myListIcon.animate()
            //         .scaleX(1.3f).scaleY(1.3f)
            //         .setDuration(100)
            //         .withEndAction {
            //             binding.myListIcon.animate()
            //                 .scaleX(1f).scaleY(1f)
            //                 .setDuration(100)
            //                 .start()
            //         }.start()

            viewModel.toggleFavorite(dao, movie)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
