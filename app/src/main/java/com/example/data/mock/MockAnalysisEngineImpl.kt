package com.example.data.mock

import com.example.core.engine.analysis.AnalysisEngine
import com.example.core.engine.analysis.AnalysisResult
import com.example.core.engine.analysis.Finding
import com.example.core.workspace.Project
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class MockAnalysisEngineImpl : AnalysisEngine {
    override fun analyze(project: Project): Flow<AnalysisResult> = flow {
        delay(1200) // Simulate processing time
        
        val findings = listOf(
            Finding(
                id = "F-001",
                category = Finding.Category.SECURITY,
                severity = Finding.Severity.CRITICAL,
                description = "PII leakage risk in logging layer. Fix required.",
                location = "com.example.auth.LoggingInterceptor"
            ),
            Finding(
                id = "F-002",
                category = Finding.Category.ARCHITECTURE,
                severity = Finding.Severity.INFO,
                description = "Clean Arch + SOLID compliant. High decoupling.",
                location = "com.example.core"
            ),
            Finding(
                id = "F-003",
                category = Finding.Category.PERFORMANCE,
                severity = Finding.Severity.HIGH,
                description = "99th percentile latency. Memory leak in GC detected.",
                location = "com.example.data.GarbageCollector"
            ),
            Finding(
                id = "F-004",
                category = Finding.Category.DEPENDENCY,
                severity = Finding.Severity.MEDIUM,
                description = "Outdated Retrofit version. Update recommended.",
                location = "build.gradle.kts"
            )
        )
        
        emit(AnalysisResult(
            projectId = project.id.toString(),
            timestamp = System.currentTimeMillis(),
            findings = findings
        ))
    }

    override suspend fun getFindings(projectId: String): List<Finding> {
        return emptyList() // For static fetch if needed later
    }
}
