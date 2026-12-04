package com.example.BottomNavMenu.presentation.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.BottomNavMenu.domain.usecase.WeightGainUseCase
import com.example.BottomNavMenu.domain.usecase.WeightLossUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class WeightViewModel @Inject constructor(
    private val weightGainUseCase: WeightGainUseCase,
    private val weightLossUseCase: WeightLossUseCase
) : ViewModel() {

    data class WeightUiState(
        val currentWeight: Float? = null,
        val targetWeight: Float? = null,
        val progressPercentage: Float = 0f,
        val gainedWeight: Float? = null,
        val lostWeight: Float? = null,
        val goalReached: Boolean = false,
        val error: String? = null
    )

    private val _uiState = MutableStateFlow(WeightUiState())

    val uiState: StateFlow<WeightUiState> =
        _uiState.asStateFlow()

    fun calculateWeightGain(
        initialWeight: Float,
        currentWeight: Float,
        targetWeight: Float
    ) {
        try {
            val result = weightGainUseCase(
                initialWeight = initialWeight,
                currentWeight = currentWeight,
                targetWeight = targetWeight
            )

            _uiState.value = WeightUiState(
                currentWeight = result.currentWeight,
                targetWeight = result.targetWeight,
                progressPercentage = result.progressPercentage,
                gainedWeight = result.gainedWeight,
                goalReached = result.goalReached
            )

        } catch (exception: IllegalArgumentException) {
            _uiState.value = WeightUiState(
                error = exception.message
                    ?: "Erreur lors du calcul de prise de poids."
            )
        }
    }

    fun calculateWeightLoss(
        initialWeight: Float,
        currentWeight: Float,
        targetWeight: Float
    ) {
        try {
            val result = weightLossUseCase(
                initialWeight = initialWeight,
                currentWeight = currentWeight,
                targetWeight = targetWeight
            )

            _uiState.value = WeightUiState(
                currentWeight = result.currentWeight,
                targetWeight = result.targetWeight,
                progressPercentage = result.progressPercentage,
                lostWeight = result.lostWeight,
                goalReached = result.goalReached
            )

        } catch (exception: IllegalArgumentException) {
            _uiState.value = WeightUiState(
                error = exception.message
                    ?: "Erreur lors du calcul de perte de poids."
            )
        }
    }

    fun reset() {
        _uiState.value = WeightUiState()
    }
}
