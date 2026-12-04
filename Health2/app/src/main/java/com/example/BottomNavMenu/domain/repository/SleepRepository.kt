package com.example.BottomNavMenu.domain.repository

import com.example.BottomNavMenu.data.local.entity.SleepEntity

interface SleepRepository {
    suspend fun getSleepRecords(): List<SleepEntity>
    suspend fun saveSleep(sleep: SleepEntity)
}
