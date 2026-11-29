package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.data.local.dao.WeightDao
import com.example.BottomNavMenu.domain.repository.WeightRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeightRepositoryImpl @Inject constructor(
    private val weightDao: WeightDao
) : WeightRepository {

override fun getWeights(): Flow<List<WeightEntity>> {
    return weightDao.observeAll()
}

override fun observeLatestWeight(): Flow<WeightEntity?> {
    return weightDao.observeLatest()
}

override suspend fun getLatestWeight(): WeightEntity? {
    return weightDao.getLatest()
}

override suspend fun saveWeight(weight: WeightEntity) {
    weightDao.insert(weight)
}

override suspend fun deleteWeight(id: Long) {
    weightDao.delete(id)
}

}