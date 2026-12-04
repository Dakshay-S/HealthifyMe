package com.example.BottomNavMenu.data.repository

import com.example.BottomNavMenu.domain.repository.SuggestionRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SuggestionRepositoryImpl @Inject constructor() : SuggestionRepository {

    override suspend fun getSuggestions(): Result<List<String>> {
        return try {
            val suggestions = listOf(
                "Buvez suffisamment d'eau chaque jour.",
                "Pratiquez une activité physique régulièrement.",
                "Privilégiez une alimentation équilibrée.",
                "Dormez suffisamment pour favoriser la récupération.",
                "Prenez le temps de vous reposer."
            )

            Result.success(suggestions)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
