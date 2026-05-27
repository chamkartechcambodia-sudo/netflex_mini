package com.example.android.mininetflix.mylist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.android.mininetflix.mylist.data.AppDatabase
import com.example.android.mininetflix.network.Movie

// Sprint 9 — AndroidViewModel because we need an Application context to
// open the database. The default ViewModel factory knows how to inject
// the Application — no factory boilerplate needed.
class MyListViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).favoriteDao()

    // Convert each FavoriteMovie row back to a Movie so MyListFragment
    // can re-use MoviePosterAdapter without any changes.
    val favorites: LiveData<List<Movie>> = dao.observeAll().map { list ->
        list.map { it.toMovie() }
    }
}
