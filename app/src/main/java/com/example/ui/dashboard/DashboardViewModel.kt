package com.example.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.core.engine.analysis.AnalysisResult
import com.example.core.workspace.Project
import com.example.data.mock.MockAnalysisEngineImpl
import com.example.domain.usecase.AnalyzeProjectUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import java.util.UUID

sealed class DashboardUiState {
    object Loading : DashboardUiState()
    data class Success(val analysisResult: AnalysisResult) : DashboardUiState()
    data class Error(val message: String) : DashboardUiState()
}

class DashboardViewModel(
    private val analyzeProjectUseCase: AnalyzeProjectUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        val dummyProject = Project(
            id = UUID.randomUUID(),
            name = "Nexus Core",
            description = "Enterprise infrastructure audit.",
            repositoryUrl = "https://github.com/example/nexus-core"
        )
        analyzeProject(dummyProject)
    }

    private fun analyzeProject(project: Project) {
        viewModelScope.launch {
            analyzeProjectUseCase(project)
                .onStart { _uiState.value = DashboardUiState.Loading }
                .catch { e -> _uiState.value = DashboardUiState.Error(e.message ?: "Unknown error") }
                .collect { result ->
                    _uiState.value = DashboardUiState.Success(result)
                }
        }
    }
}

class DashboardViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            val engine = MockAnalysisEngineImpl()
            val useCase = AnalyzeProjectUseCase(engine)
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(useCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
