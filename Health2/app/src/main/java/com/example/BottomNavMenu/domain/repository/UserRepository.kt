package com.example.BottomNavMenu.domain.repository

import com.example.BottomNavMenu.data.local.entity.UserEntity

interface UserRepository {
    suspend fun getUser(): UserEntity?
    suspend fun saveUser(user: UserEntity)
}
