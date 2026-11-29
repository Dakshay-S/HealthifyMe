package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.data.local.db.dao.UserStatsDao
import com.example.BottomNavMenu.data.local.db.entity.UserStatsEntity
import com.example.BottomNavMenu.data.remote.api.ApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserStatsRepositoryImpl @Inject constructor(
    private val userStatsDao: UserStatsDao,
    private val apiService: ApiService
) : UserStatsRepository {

    override fun getAllStats(
        userId: String
    ): Flow<List<UserStatsEntity>> {
        return userStatsDao.getAllStats(userId)
    }

    override suspend fun getLatestStats(
        userId: String
    ): UserStatsEntity? {
        return userStatsDao.getLatestStats(userId)
    }

    override suspend fun insertStats(
        stats: UserStatsEntity
    ): Long {
        return userStatsDao.insert(
            stats.copy(isSynced = false)
        )
    }

    override fun getStatsBetweenDates(
        userId: String,
        startDate: Long,
        endDate: Long
    ): Flow<List<UserStatsEntity>> {
        return userStatsDao.getStatsBetweenDates(
            userId,
            startDate,
            endDate
        )
    }

    override suspend fun synchronizeStats(
        userId: String
    ): Result<Unit> {
        return try {
            val unsyncedStats =
                userStatsDao.getUnsyncedStats(userId)

            for (stats in unsyncedStats) {

                val response = apiService.uploadUserStats(
                    userId = userId,
                    stats = stats
                )

                if (!response.isSuccessful) {
                    return Result.failure(
                        Exception("Server error: ${response.code()}")
                    )
                }

                if (response.body() == null) {
                    return Result.failure(
                        Exception("Empty server response")
                    )
                }

                userStatsDao.markAsSynced(
                    id = stats.id,
                    syncTimestamp = System.currentTimeMillis()
                )
            }

            Result.success(Unit)

        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    override suspend fun refreshStats(
        userId: String
    ): Result<Unit> {
        return try {
            val response = apiService.getUserStats(userId)

            if (!response.isSuccessful) {
                return Result.failure(
                    Exception("Server error: ${response.code()}")
                )
            }

            val remoteStats = response.body()
                ?: return Result.failure(
                    Exception("No data received")
                )

            userStatsDao.insertAll(
                remoteStats.map {
                    it.copy(isSynced = true)
                }
            )

            Result.success(Unit)

        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    override suspend fun deleteAllStats(userId: String) {
        userStatsDao.deleteAllStats(userId)
    }

    suspend fun countStats(userId: String): Int {
        return userStatsDao.countStats(userId)
    }
}
