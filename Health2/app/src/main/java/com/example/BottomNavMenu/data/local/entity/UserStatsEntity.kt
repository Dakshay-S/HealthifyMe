package com.example.BottomNavMenu.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: String,
    val steps: Int = 0,
    val calories: Float = 0f,
    val distance: Float = 0f,
    val timestamp: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)
