package com.workplacepsychsafetyos.core.tenant.domain

/**
 * Seeded demo organization. Isolation key for the in-memory mock source of truth.
 */
data class DemoTenant(
    val id: String,
    val name: String,
    val region: String,
    val headcountBand: String,
    val anonymityThresholdK: Int,
    val retentionDays: Int,
    val legalModuleEnabled: Boolean,
)

/**
 * Team within a tenant. Aggregation and k-threshold apply at this scope for managers.
 */
data class DemoTeam(
    val id: String,
    val tenantId: String,
    val name: String,
    val headcount: Int,
)
