package com.example.core.workspace

import java.util.UUID

data class Workspace(
    val id: UUID,
    val name: String,
    val projects: List<Project>
)

data class Project(
    val id: UUID,
    val name: String,
    val description: String,
    val repositoryUrl: String?
)
