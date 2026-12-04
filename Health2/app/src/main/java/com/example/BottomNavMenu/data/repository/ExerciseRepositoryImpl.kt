package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.data.remote.dto.ExerciseDto
import com.example.BottomNavMenu.domain.repository.ExerciseRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExerciseRepositoryImpl @Inject constructor() : ExerciseRepository {

    private val exercises = listOf(
        ExerciseDto(
            id = "1",
            name = "Course à pied",
            description = "Exercice cardiovasculaire.",
            category = "Cardio",
            duration = 30,
            calories = 250f,
            difficulty = "Débutant"
        ),
        ExerciseDto(
            id = "2",
            name = "Pompes",
            description = "Renforcement musculaire du haut du corps.",
            category = "Musculation",
            duration = 15,
            calories = 100f,
            difficulty = "Intermédiaire"
        ),
        ExerciseDto(
            id = "3",
            name = "Squats",
            description = "Renforcement des jambes.",
            category = "Musculation",
            duration = 20,
            calories = 150f,
            difficulty = "Débutant"
        )
    )

    override suspend fun getExercises(
        category: String?
    ): Result<List<ExerciseDto>> {
        return try {
            val result = if (category.isNullOrBlank()) {
                exercises
            } else {
                exercises.filter {
                    it.category.equals(category, ignoreCase = true)
                }
            }

            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getExerciseById(
        id: String
    ): Result<ExerciseDto> {
        return try {
            val exercise = exercises.find { it.id == id }
                ?: throw NoSuchElementException("Exercice introuvable : $id")

            Result.success(exercise)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
