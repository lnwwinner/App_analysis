package com.example.core.engine.repository

import com.example.core.workspace.Project
import kotlinx.coroutines.flow.Flow

interface RepositoryIntelligence {
    fun evaluateHealth(project: Project): Flow<RepositoryHealth>
    suspend fun getDebtTrend(projectId: String): List<TrendDataPoint>
}

data class RepositoryHealth(
    val branchQualityScore: Float,
    val commitQualityScore: Float,
    val dependencyAgingScore: Float,
    val releaseStabilityScore: Float,
    val overallScore: Float
)

data class TrendDataPoint(
    val timestamp: Long,
    val technicalDebtScore: Float
)
