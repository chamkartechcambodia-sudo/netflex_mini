package com.example.android.mininetflix.mylist.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.android.mininetflix.network.Movie

// Sprint 9 — Room entity. One row of the favorite_movies table.
// Separate from network Movie so this class can carry Room annotations
// without polluting the network DTO.
@Entity(tableName = "favorite_movies")
data class FavoriteMovie(
    @PrimaryKey val id: Int,
    val title: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val voteAverage: Double,
    val releaseDate: String?
) {
    // Convert back to the network model so My List can reuse MoviePosterAdapter.
    fun toMovie(): Movie = Movie(
        id, title, overview, posterPath, backdropPath, voteAverage, releaseDate
    )

    companion object {
        fun fromMovie(m: Movie): FavoriteMovie = FavoriteMovie(
            m.id, m.title, m.overview, m.posterPath, m.backdropPath, m.voteAverage, m.releaseDate
        )
    }
}
