package com.emilioaugust.seenread.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "favicon_cache",
    indices = [Index(value = ["host"], unique = true)]
)
data class FaviconCacheEntity(
    @PrimaryKey
    val host: String,
    val faviconUrl: String?,
    val updatedAt: Long = System.currentTimeMillis()
)