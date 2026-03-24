package com.akashvgnair.taskForge.domain.repositories

import com.akashvgnair.taskForge.domain.model.Project
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId

interface ProjectRepository : Repository<Project, ProjectId>