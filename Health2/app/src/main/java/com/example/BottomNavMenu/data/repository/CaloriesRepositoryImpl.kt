package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.data.local.dao.CaloriesDao
import com.example.BottomNavMenu.data.local.entity.CaloriesEntity
import com.example.BottomNavMenu.domain.repository.CaloriesRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CaloriesRepositoryImpl @Inject constructor(
    private val caloriesDao: CaloriesDao
) : CaloriesRepository {

    /**
     * Récupère toutes les données caloriques.
     */
    override suspend fun getCalories(): List<CaloriesEntity> {
        return caloriesDao.observeAll().let { flow ->
            kotlinx.coroutines.flow.first(flow)
        }
    }

    /**
     * Enregistre une nouvelle mesure calorique.
     */
    override suspend fun saveCalories(calories: CaloriesEntity) {
        caloriesDao.insert(calories)
    }
}
