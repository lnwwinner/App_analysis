package com.example.domain.usecase

import com.example.core.workspace.Project
import com.example.data.mock.MockAnalysisEngineImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.UUID

class AnalyzeProjectUseCaseTest {
    @Test
    fun `test use case returns analysis result with findings`() = runBlocking {
        val engine = MockAnalysisEngineImpl()
        val useCase = AnalyzeProjectUseCase(engine)
        val project = Project(
            id = UUID.randomUUID(),
            name = "Test Project",
            description = "A test project",
            repositoryUrl = null
        )
        
        val result = useCase(project).first()
        
        assertEquals(result.projectId, project.id.toString())
        assertTrue(result.findings.isNotEmpty())
        assertTrue(result.findings.any { it.category == com.example.core.engine.analysis.Finding.Category.SECURITY })
    }
}
