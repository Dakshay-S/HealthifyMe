package com.example.BottomNavMenu.domain.usecase

/**

UseCase permettant de suivre un objectif de perte de poids.
Les poids sont exprimés en kilogrammes. */ 
class WeightLossUseCase {

        data class WeightLossResult( 
            val currentWeight: Float, 
            val targetWeight: Float, 
            val lostWeight: Float, 
            val remainingWeight: Float, 
            val progressPercentage: Float, 
            val goalReached: Boolean 
        )

        operator fun invoke( 
            initialWeight: Float, 
            currentWeight: Float, 
            targetWeight: Float 
        ): WeightLossResult {

        require(initialWeight.isFinite() && initialWeight > 0f) {
            "Le poids initial est invalide."
        }

        require(currentWeight.isFinite() && currentWeight > 0f) {
            "Le poids actuel est invalide."
        }

        require(
            targetWeight.isFinite() &&
            targetWeight < initialWeight &&
            targetWeight > 0f
        ) {
            "Le poids cible doit être inférieur au poids initial."
        }

        val totalToLose = initialWeight - targetWeight

        val lost = initialWeight - currentWeight

        val progress = (
            lost / totalToLose
        ).coerceIn(0f, 1f) * 100f

        return WeightLossResult(
            currentWeight = currentWeight,
            targetWeight = targetWeight,
            lostWeight = lost.coerceAtLeast(0f),
            remainingWeight = (currentWeight - targetWeight)
                .coerceAtLeast(0f),
            progressPercentage = progress,
            goalReached = currentWeight <= targetWeight
        )
    }
}