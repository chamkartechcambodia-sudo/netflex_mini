package com.example.android.mininetflix.overview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.android.mininetflix.databinding.GridViewItemBinding
import com.example.android.mininetflix.network.Movie

// Sprint 3 — Poster Grid.
// Bridges the List<Movie> from the ViewModel to the RecyclerView grid:
// each cell shows ONE movie poster, downloaded by Glide from TMDB.
class MoviePosterAdapter :
    ListAdapter<Movie, MoviePosterAdapter.MovieViewHolder>(DiffCallback) {

    // Holds the views for ONE grid cell (via View Binding).
    class MovieViewHolder(private val binding: GridViewItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.moviePoster.contentDescription = movie.title

            // TODO (Sprint 3, Step 2) — build the image URL and load it with Glide.
            //
            //   1. Read `movie.posterPath` (note: it can be null — handle that).
            //
            //   2. If non-null, build the full TMDB image URL by gluing
            //      the base + size onto the poster_path:
            //        val fullUrl = "https://image.tmdb.org/t/p/w342$posterPath"
            //
            //   3. Use Glide to download + show the image:
            //        Glide.with(binding.moviePoster.context)
            //            .load(fullUrl)
            //            .into(binding.moviePoster)
            //
            //   4. If posterPath is null, clear the ImageView:
            //        binding.moviePoster.setImageDrawable(null)
            //
            //   📖 Reference: student-guides/Phase3-Poster-Grid.html — Step 2.
        }
    }

    // DiffUtil lets ListAdapter compute the minimal change set when the list
    // updates — so the RecyclerView animates only the cells that changed.
    companion object DiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) =
            oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        return MovieViewHolder(
            GridViewItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
