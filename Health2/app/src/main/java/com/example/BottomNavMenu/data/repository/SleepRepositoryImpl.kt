package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.data.local.dao.SleepDao
import com.example.BottomNavMenu.domain.repository.SleepRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SleepRepositoryImpl @Inject constructor(
    private val sleepDao: SleepDao
) : SleepRepository {
override suspend fun getSleepRecords(): List<SleepEntity> {
    return sleepDao.observeAll().let { flow ->
        kotlinx.coroutines.flow.first(flow)
    }
}

override suspend fun saveSleep(sleep: SleepEntity) {
    sleepDao.insert(sleep)
}

}
