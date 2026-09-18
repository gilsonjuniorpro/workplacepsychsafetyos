package com.workplacepsychsafetyos.core.directory.domain

enum class DirectorySyncStatus { SYNCED, PENDING, CONFLICT, FAILED }

data class DirectorySyncState(
    val status: DirectorySyncStatus,
    val message: String,
)
