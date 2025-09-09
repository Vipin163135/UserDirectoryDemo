package com.demo.userdirectoryapp.database


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.demo.userdirectoryapp.data.model.UserData
import kotlinx.coroutines.flow.Flow


@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    fun getFavorites(): Flow<List<UserData>>


    @Query("SELECT EXISTS(SELECT 1 FROM users WHERE email = :uuid)")
    fun isFavorite(uuid: String): Flow<Boolean>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFavorite(entity: UserData)


    @Query("DELETE FROM users WHERE email = :uuid")
    suspend fun deleteFavorite(uuid: String)
}