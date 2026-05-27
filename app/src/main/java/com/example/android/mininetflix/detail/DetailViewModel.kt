package com.example.android.mininetflix.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android.mininetflix.BuildConfig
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

                // TODO 1 — pick the best YouTube trailer key from `response.results`.
                //   👉 Reference: student-guides/Sprint6-Play-Trailer.html — Step 3.
                //
                //   Priority order (try them in order, take the first match):
                //     1. site == "YouTube" && type == "Trailer" && official == true
                //     2. fallback: site == "YouTube" && type == "Trailer"  (any)
                //   Then set _trailerKey.value to that Video's .key
                //   (or leave it null if no trailer was found).
                //
                //   Example shape:
                //     val trailer = response.results.firstOrNull {
                //         it.site == "YouTube" && it.type == "Trailer" && it.official
                //     } ?: response.results.firstOrNull {
                //         it.site == "YouTube" && it.type == "Trailer"
                //     }
                //     _trailerKey.value = trailer?.key

            } catch (e: Exception) {
                // Network error → no trailer button (silent failure is fine here).
                _trailerKey.value = null
            }
        }
    }
}
