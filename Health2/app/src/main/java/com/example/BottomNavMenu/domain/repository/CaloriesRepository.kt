package com.example.BottomNavMenu.domain.repository

import com.example.BottomNavMenu.data.local.entity.CaloriesEntity

interface CaloriesRepository {
    suspend fun getCalories(): List<CaloriesEntity>
    suspend fun saveCalories(calories: CaloriesEntity)
}
