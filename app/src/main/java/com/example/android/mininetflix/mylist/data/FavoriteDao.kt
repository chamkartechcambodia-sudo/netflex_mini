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

    // TODO 1 — declare the 4 DAO methods.
    //   👉 Reference: student-guides/Sprint9-My-List.html — Step 2b.
    //
    //   The four queries the rest of the app needs:
    //
    //     1. observeAll(): LiveData<List<FavoriteMovie>>
    //        @Query("SELECT * FROM favorite_movies ORDER BY id DESC")
    //        — REACTIVE: Room re-emits whenever the table changes, so the
    //          My List screen updates automatically on insert/delete.
    //
    //     2. suspend fun exists(movieId: Int): Boolean
    //        @Query("SELECT EXISTS(SELECT 1 FROM favorite_movies WHERE id = :movieId)")
    //        — ONE-SHOT: Detail uses it to check if the heart should
    //          start filled or outline.
    //
    //     3. suspend fun insert(movie: FavoriteMovie)
    //        @Insert(onConflict = OnConflictStrategy.REPLACE)
    //
    //     4. suspend fun delete(movieId: Int)
    //        @Query("DELETE FROM favorite_movies WHERE id = :movieId")
    //
    //   Add them inside this interface. Do NOT write a method body — KSP
    //   generates the implementation at compile time.
}
