package com.example.BottomNavMenu.domain.repository

import com.example.BottomNavMenu.data.local.entity.StepsEntity

interface StepsRepository {
    suspend fun getSteps(): List<StepsEntity>
    suspend fun saveSteps(steps: StepsEntity)
}
