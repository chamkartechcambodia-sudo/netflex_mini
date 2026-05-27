package com.example.android.mininetflix.mylist.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

// Sprint 9 — DAO (Data Access Object) for favorite_movies.
//
// Notice: NO method body. Just declarations + @Query annotations.
// KSP reads these at compile time and GENERATES a FavoriteDao_Impl class
// with the real SQLite code. Look in build/generated/ksp/.../ after a
// successful Sync to see it.
@Dao
interface FavoriteDao {

    // REACTIVE — Room re-emits this LiveData every time the table changes,
    // so the My List screen updates automatically on insert/delete.
    @Query("SELECT * FROM favorite_movies ORDER BY id DESC")
    fun observeAll(): LiveData<List<FavoriteMovie>>

    // ONE-SHOT — Detail uses this to decide if the heart should start
    // filled or outline.
    @Query("SELECT EXISTS(SELECT 1 FROM favorite_movies WHERE id = :movieId)")
    suspend fun exists(movieId: Int): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: FavoriteMovie)

    @Query("DELETE FROM favorite_movies WHERE id = :movieId")
    suspend fun delete(movieId: Int)
}
