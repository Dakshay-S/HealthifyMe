package com.example.BottomNavMenu.domain.repository

import com.example.BottomNavMenu.data.remote.dto.ExerciseDto

interface ExerciseRepository {

    suspend fun getExercises(
        category: String? = null
    ): Result<List<ExerciseDto>>

    suspend fun getExerciseById(
        id: String
    ): Result<ExerciseDto>
}
