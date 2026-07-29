package com.example.core.engine.analysis

import com.example.core.workspace.Project
import kotlinx.coroutines.flow.Flow

interface AnalysisEngine {
    fun analyze(project: Project): Flow<AnalysisResult>
    suspend fun getFindings(projectId: String): List<Finding>
}

data class AnalysisResult(
    val projectId: String,
    val timestamp: Long,
    val findings: List<Finding>
)

data class Finding(
    val id: String,
    val category: Category,
    val severity: Severity,
    val description: String,
    val location: String? // File path, module, etc.
) {
    enum class Category {
        SOURCE_CODE, APK, ARCHITECTURE, DEPENDENCY, SECURITY, PERFORMANCE, BUILD, GIT
    }
    
    enum class Severity {
        INFO, LOW, MEDIUM, HIGH, CRITICAL
    }
}
