package com.example.BottomNavMenu.domain.repository

import com.example.BottomNavMenu.data.local.entity.WeightEntity

interface WeightRepository {
    suspend fun getWeights(): List<WeightEntity>
    suspend fun saveWeight(weight: WeightEntity)
}
