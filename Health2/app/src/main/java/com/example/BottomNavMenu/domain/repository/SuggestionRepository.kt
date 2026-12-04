package com.example.BottomNavMenu.domain.repository

interface SuggestionRepository {

    suspend fun getSuggestions(): Result<List<String>>
}
