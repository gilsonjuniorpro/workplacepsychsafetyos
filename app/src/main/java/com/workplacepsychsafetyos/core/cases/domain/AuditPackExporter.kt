package com.workplacepsychsafetyos.core.cases.domain

data class AuditPack(
    val caseId: String,
    val payload: String,
)

interface AuditPackExporter {
    suspend fun export(case: SafetyCase): AuditPack
}
