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

            val posterPath = movie.posterPath
            if (posterPath != null) {
                // Glue base + size onto poster_path to get the full TMDB image URL.
                val fullUrl = "https://image.tmdb.org/t/p/w342$posterPath"
                Glide.with(binding.moviePoster.context)
                    .load(fullUrl)
                    // TODO 2 (optional) — show the error drawable if this poster fails to load.
                    //   👉 Reference: student-guides/Phase4-Loading-Error-UI.html — Step 4.
                    //
                    //   Add ONE line to this Glide chain, right above .into(...):
                    //     .error(R.drawable.ic_connection_error)
                    //
                    //   When you type R, press Alt+Enter and pick
                    //   com.example.android.mininetflix.R.
                    .into(binding.moviePoster)
            } else {
                binding.moviePoster.setImageDrawable(null)
            }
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
