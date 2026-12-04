package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.data.local.dao.StepsDao
import com.example.BottomNavMenu.domain.repository.StepsRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StepsRepositoryImpl @Inject constructor(
    private val stepsDao: StepsDao
) : StepsRepository {

override suspend fun getSteps(): List<StepsEntity> {
    return stepsDao.observeAll().first()
}

override suspend fun saveSteps(steps: StepsEntity) {
    stepsDao.insert(steps)
}

}
