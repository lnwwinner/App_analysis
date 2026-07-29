package com.example.core.engine.recommendation

import com.example.core.engine.analysis.Finding
import kotlinx.coroutines.flow.Flow

interface RecommendationEngine {
    fun generateRecommendations(findings: List<Finding>): Flow<List<Recommendation>>
}

data class Recommendation(
    val id: String,
    val relatedFindings: List<String>, // Finding IDs
    val title: String,
    val description: String,
    val priority: Priority,
    val estimatedEffort: Effort,
    val estimatedImpact: Impact,
    val confidenceScore: Float, // 0.0 to 1.0
    val riskLevel: RiskLevel,
    val implementationPlan: List<Task>
)

enum class Priority { LOW, NORMAL, HIGH, URGENT }
enum class Effort { TRIVIAL, SMALL, MEDIUM, LARGE, XLARGE }
enum class Impact { MINOR, MODERATE, SIGNIFICANT, TRANSFORMATION }
enum class RiskLevel { SAFE, LOW, MODERATE, HIGH }

data class Task(val description: String, val isCompleted: Boolean = false)
