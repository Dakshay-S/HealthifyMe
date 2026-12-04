package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.data.local.dao.UserDao
import com.example.BottomNavMenu.domain.repository.UserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {

override fun observeUser(userId: String): Flow<UserEntity?> {
    return userDao.observeUser(userId)
}

override suspend fun getUser(userId: String): UserEntity? {
    return userDao.getUser(userId)
}

override suspend fun saveUser(user: UserEntity) {
    userDao.insert(user)
}

override suspend fun updateUser(user: UserEntity) {
    userDao.update(user)
}

override suspend fun deleteUser(userId: String) {
    userDao.delete(userId)
}

}
