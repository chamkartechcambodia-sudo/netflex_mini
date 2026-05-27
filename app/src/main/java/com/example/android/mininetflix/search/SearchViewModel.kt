package com.example.android.mininetflix.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.example.android.mininetflix.BuildConfig
import com.example.android.mininetflix.network.Movie
import com.example.android.mininetflix.network.TmdbApi
import com.example.android.mininetflix.overview.TmdbApiStatus
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Sprint 8 — Search ViewModel.
// The trick: each keystroke calls onQueryChanged(), but we don't want to fire
// a network request for every letter. We DEBOUNCE 300ms — cancel the
// previous pending request, wait, then fire. No Flow, just a Job + delay.
//
// ⚠ Init order matters: AndroidX Lifecycle 2.8+ runs LiveData.map eagerly at
// the .map() call site if the source already has a value. The transform
// below reads _lastQuery — so _lastQuery MUST be declared BEFORE statusMessage.
class SearchViewModel : ViewModel() {

    // Declared first because statusMessage's .map { } reads it (see comment above).
    private var _lastQuery: String = ""

    private val _status = MutableLiveData(TmdbApiStatus.DONE)
    val status: LiveData<TmdbApiStatus> = _status

    private val _results = MutableLiveData<List<Movie>>(emptyList())
    val results: LiveData<List<Movie>> = _results

    val statusMessage: LiveData<String> = _status.map { state ->
        when {
            _lastQuery.isBlank() -> "Type to search movies."
            state == TmdbApiStatus.LOADING -> "Searching…"
            state == TmdbApiStatus.ERROR -> "⚠ Couldn't search."
            _results.value.isNullOrEmpty() -> "No movies match \"$_lastQuery\"."
            else -> ""
        }
    }

    private var searchJob: Job? = null

    fun onQueryChanged(query: String) {
        _lastQuery = query.trim()

        if (_lastQuery.isBlank()) {
            // Empty input — clear results and bail (no network call).
            _results.value = emptyList()
            _status.value = TmdbApiStatus.DONE
            return
        }

        // TODO 1 — debounce 300ms via Job cancellation, then fetch.
        //   👉 Reference: student-guides/Sprint8-Search.html — Step 3.
        //
        //   1. Cancel the previous in-flight search:
        //        searchJob?.cancel()
        //
        //   2. Start a new coroutine and wait 300ms before firing the request.
        //      If the user types again within that window, step 1 cancels this
        //      job and a fresh one starts — so the API is called only once
        //      AFTER they stop typing:
        //
        //        searchJob = viewModelScope.launch {
        //            delay(300)
        //            _status.value = TmdbApiStatus.LOADING
        //            try {
        //                val response = TmdbApi.retrofitService.searchMovies(
        //                    BuildConfig.TMDB_API_KEY, _lastQuery
        //                )
        //                _results.value = response.results
        //                _status.value = TmdbApiStatus.DONE
        //            } catch (e: Exception) {
        //                _results.value = emptyList()
        //                _status.value = TmdbApiStatus.ERROR
        //            }
        //        }
    }
}
