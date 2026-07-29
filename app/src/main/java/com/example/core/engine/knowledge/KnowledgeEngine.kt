package com.example.core.engine.knowledge

interface KnowledgeEngine {
    suspend fun getProjectMemory(projectId: String): ProjectMemory
    suspend fun recordDecision(projectId: String, decision: ArchitectureDecision)
    suspend fun updateConvention(projectId: String, convention: CodingConvention)
}

data class ProjectMemory(
    val conventions: List<CodingConvention>,
    val decisions: List<ArchitectureDecision>,
    val limitations: List<KnownLimitation>,
    val history: List<ProjectEvent>
)

data class ArchitectureDecision(
    val id: String,
    val title: String,
    val context: String,
    val decision: String,
    val consequences: String,
    val status: DecisionStatus
)

enum class DecisionStatus {
    PROPOSED, ACCEPTED, DEPRECATED, SUPERSEDED, REJECTED
}

data class CodingConvention(val rule: String, val rationale: String)
data class KnownLimitation(val description: String, val impact: String)
data class ProjectEvent(val timestamp: Long, val description: String)
