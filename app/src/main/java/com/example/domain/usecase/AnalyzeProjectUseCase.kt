package com.example.domain.usecase

import com.example.core.engine.analysis.AnalysisEngine
import com.example.core.engine.analysis.AnalysisResult
import com.example.core.workspace.Project
import kotlinx.coroutines.flow.Flow

class AnalyzeProjectUseCase(
    private val analysisEngine: AnalysisEngine
) {
    operator fun invoke(project: Project): Flow<AnalysisResult> {
        return analysisEngine.analyze(project)
    }
}
