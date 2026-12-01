package com.emilioaugust.seenread.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.emilioaugust.seenread.data.entity.FaviconCacheEntity

@Dao
interface FaviconCacheDao {

    @Query("SELECT * FROM favicon_cache WHERE host = :host LIMIT 1")
    suspend fun getByHost(host: String): FaviconCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: FaviconCacheEntity)
}