package com.workplacepsychsafetyos.core.cases.data

import com.workplacepsychsafetyos.core.cases.domain.AuditPack
import com.workplacepsychsafetyos.core.cases.domain.AuditPackExporter
import com.workplacepsychsafetyos.core.cases.domain.SafetyCase
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JsonAuditPackExporter @Inject constructor() : AuditPackExporter {
    override suspend fun export(case: SafetyCase): AuditPack {
        val payload = buildString {
            append("{")
            append("\"caseId\":\"").append(case.id).append("\",")
            append("\"tenantId\":\"").append(case.tenantId).append("\",")
            append("\"status\":\"").append(case.status).append("\",")
            append("\"legalHold\":").append(case.legalHold).append(",")
            append("\"title\":\"").append(case.title).append("\"")
            append("}")
        }
        return AuditPack(caseId = case.id, payload = payload)
    }
}
