package com.workplacepsychsafetyos.core.tenant.domain

import kotlinx.coroutines.flow.Flow

/**
 * Read-only catalog of seeded demo tenants and teams.
 * Writes stay out of Phase 1; isolation is enforced by tenantId on mock stores.
 */
interface TenantRepository {
    val tenants: Flow<List<DemoTenant>>

    val teams: Flow<List<DemoTeam>>

    fun observeTeams(tenantId: String): Flow<List<DemoTeam>>

    suspend fun getTenant(tenantId: String): DemoTenant?

    suspend fun getTeam(tenantId: String, teamId: String): DemoTeam?
}
