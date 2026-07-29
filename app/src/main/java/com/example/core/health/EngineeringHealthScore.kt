package com.example.core.health

import com.example.core.workspace.Project
import kotlinx.coroutines.flow.Flow

interface HealthEvaluator {
    fun evaluateOverallHealth(project: Project): Flow<EngineeringHealth>
}

data class EngineeringHealth(
    val overallScore: Float, // 0 to 100
    val dimensions: HealthDimensions,
    val timestamp: Long
)

data class HealthDimensions(
    val architecture: Float,
    val security: Float,
    val performance: Float,
    val maintainability: Float,
    val scalability: Float,
    val technicalDebt: Float,
    val codeQuality: Float,
    val testing: Float,
    val developerExperience: Float
)
