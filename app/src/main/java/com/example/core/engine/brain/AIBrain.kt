package com.example.core.engine.brain

import com.example.core.engine.knowledge.ProjectMemory

interface AIBrain {
    suspend fun evaluateArchitecture(context: ArchitectureContext): EngineeringReasoning
    suspend fun challengeIdea(idea: String, memory: ProjectMemory): EngineeringReasoning
    suspend fun predictScalabilityIssues(context: ArchitectureContext): List<IssuePrediction>
    suspend fun provideContextualAssistance(screenContext: String, query: String): EngineeringReasoning
}

data class ArchitectureContext(
    val components: List<String>,
    val relationships: List<String>
)

data class EngineeringReasoning(
    val analysis: String,
    val tradeOffs: List<TradeOff>,
    val conclusion: String
)

data class TradeOff(val aspect: String, val pros: List<String>, val cons: List<String>)
data class IssuePrediction(val issue: String, val probability: Float, val reasoning: String)
