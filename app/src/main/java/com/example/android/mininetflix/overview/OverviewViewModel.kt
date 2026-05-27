package com.example.android.mininetflix.overview

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.example.android.mininetflix.BuildConfig
import com.example.android.mininetflix.network.Movie
import com.example.android.mininetflix.network.TmdbApi
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

// Sprint 2 — the three states a network request can be in (unchanged).
enum class TmdbApiStatus { LOADING, ERROR, DONE }

// Sprint 7 — rewritten to feed a Netflix-style Home with 4 horizontal rows
// + 1 featured movie for the hero. All 4 lists are fetched IN PARALLEL.
class OverviewViewModel : ViewModel() {

    // Network status (drives the spinner / error overlay on Home).
    private val _status = MutableLiveData<TmdbApiStatus>()
    val status: LiveData<TmdbApiStatus> get() = _status

    val statusMessage: LiveData<String> = status.map { state ->
        when (state) {
            TmdbApiStatus.LOADING -> "Loading movies…"
            TmdbApiStatus.ERROR -> "⚠ Couldn't load movies.\nCheck your Internet connection."
            else -> ""
        }
    }

    // 4 LiveData — one per row.
    private val _popular = MutableLiveData<List<Movie>>(emptyList())
    val popular: LiveData<List<Movie>> = _popular

    private val _topRated = MutableLiveData<List<Movie>>(emptyList())
    val topRated: LiveData<List<Movie>> = _topRated

    private val _nowPlaying = MutableLiveData<List<Movie>>(emptyList())
    val nowPlaying: LiveData<List<Movie>> = _nowPlaying

    private val _upcoming = MutableLiveData<List<Movie>>(emptyList())
    val upcoming: LiveData<List<Movie>> = _upcoming

    // Featured = the first popular movie — drives the hero image + title.
    private val _featured = MutableLiveData<Movie?>(null)
    val featured: LiveData<Movie?> = _featured

    init {
        loadHome()
    }

    private fun loadHome() {
        viewModelScope.launch {
            _status.value = TmdbApiStatus.LOADING
            try {
                // TODO 1 — fetch the 4 endpoints IN PARALLEL, then set the
                //           5 LiveData (4 rows + featured).
                //   👉 Reference: student-guides/Sprint7-Netflix-Home.html — Step 2.
                //
                //   Naive sequential code would take ~4× longer than this. Use
                //   `async { … }` 4 times to fire all requests at once, then
                //   `.await()` to collect results.
                //
                //   ⚠ Wrap the async/await block in `coroutineScope { }` INSIDE
                //   the try. Otherwise a single async failure (e.g. offline)
                //   propagates up to viewModelScope's job and crashes the app
                //   even though try/catch caught the rethrown exception.
                //   (Structured concurrency: keep child failures contained.)
                //
                //   Example shape:
                //     val key = BuildConfig.TMDB_API_KEY
                //     coroutineScope {
                //         val popularDeferred    = async { TmdbApi.retrofitService.getPopular(key) }
                //         val topRatedDeferred   = async { TmdbApi.retrofitService.getTopRated(key) }
                //         val nowPlayingDeferred = async { TmdbApi.retrofitService.getNowPlaying(key) }
                //         val upcomingDeferred   = async { TmdbApi.retrofitService.getUpcoming(key) }
                //
                //         _popular.value    = popularDeferred.await().results
                //         _topRated.value   = topRatedDeferred.await().results
                //         _nowPlaying.value = nowPlayingDeferred.await().results
                //         _upcoming.value   = upcomingDeferred.await().results
                //         _featured.value   = _popular.value?.firstOrNull()
                //     }

                _status.value = TmdbApiStatus.DONE
            } catch (e: Exception) {
                _status.value = TmdbApiStatus.ERROR
            }
        }
    }
}
