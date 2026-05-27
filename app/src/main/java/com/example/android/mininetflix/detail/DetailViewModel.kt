package com.example.android.mininetflix.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android.mininetflix.BuildConfig
import com.example.android.mininetflix.mylist.data.FavoriteDao
import com.example.android.mininetflix.mylist.data.FavoriteMovie
import com.example.android.mininetflix.network.Movie
import com.example.android.mininetflix.network.TmdbApi
import kotlinx.coroutines.launch

// Sprint 6 — Detail screen's own ViewModel. Fetches the trailer key for the
// currently selected movie (a "secondary" fetch — the Movie itself was passed
// in through SafeArgs).
class DetailViewModel : ViewModel() {

    // null = no trailer found yet (or none exists). DetailFragment hides the
    // Play Trailer button until this becomes non-null.
    private val _trailerKey = MutableLiveData<String?>(null)
    val trailerKey: LiveData<String?> = _trailerKey

    fun loadTrailer(movieId: Int) {
        viewModelScope.launch {
            try {
                val response = TmdbApi.retrofitService.getMovieVideos(
                    movieId,
                    BuildConfig.TMDB_API_KEY
                )

                val trailer = response.results.firstOrNull {
                    it.site == "YouTube" && it.type == "Trailer" && it.official
                } ?: response.results.firstOrNull {
                    it.site == "YouTube" && it.type == "Trailer"
                }
                _trailerKey.value = trailer?.key

            } catch (e: Exception) {
                // Network error → no trailer button (silent failure is fine here).
                _trailerKey.value = null
            }
        }
    }

    // --- Sprint 9 — favorite (My List) state ---

    // DetailFragment observes this and swaps the heart drawable accordingly.
    private val _isFavorite = MutableLiveData(false)
    val isFavorite: LiveData<Boolean> = _isFavorite

    fun checkFavorite(dao: FavoriteDao, movieId: Int) {
        viewModelScope.launch {
            _isFavorite.value = dao.exists(movieId)
        }
    }

    fun toggleFavorite(dao: FavoriteDao, movie: Movie) {
        viewModelScope.launch {
            // TODO 2 — toggle the favorite for this movie.
            //   👉 Reference: student-guides/Sprint9-My-List.html — Step 5a.
            //
            //   Read the current state via _isFavorite.value, then:
            //     - if currently a favorite  → dao.delete(movie.id)
            //       and set _isFavorite.value = false
            //     - otherwise                → dao.insert(FavoriteMovie.fromMovie(movie))
            //       and set _isFavorite.value = true
            //
            //   Example shape:
            //     val currentlyFav = _isFavorite.value == true
            //     if (currentlyFav) {
            //         dao.delete(movie.id)
            //         _isFavorite.value = false
            //     } else {
            //         dao.insert(FavoriteMovie.fromMovie(movie))
            //         _isFavorite.value = true
            //     }
        }
    }
}
