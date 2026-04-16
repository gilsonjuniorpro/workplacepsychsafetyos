package com.workplacepsychsafetyos.core.tenant.data

import com.workplacepsychsafetyos.core.tenant.domain.DemoTeam
import com.workplacepsychsafetyos.core.tenant.domain.DemoTenant
import com.workplacepsychsafetyos.core.tenant.domain.TenantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryTenantRepository @Inject constructor() : TenantRepository {

    private val seededTenants = MutableStateFlow(DemoTenantSeeds.tenants)
    private val seededTeams = MutableStateFlow(DemoTenantSeeds.teams)

    override val tenants: Flow<List<DemoTenant>> = seededTenants.asStateFlow()

    override val teams: Flow<List<DemoTeam>> = seededTeams.asStateFlow()

    override fun observeTeams(tenantId: String): Flow<List<DemoTeam>> =
        seededTeams.map { teams -> teams.filter { it.tenantId == tenantId } }

    override suspend fun getTenant(tenantId: String): DemoTenant? =
        seededTenants.value.firstOrNull { it.id == tenantId }

    override suspend fun getTeam(tenantId: String, teamId: String): DemoTeam? =
        seededTeams.value.firstOrNull { it.tenantId == tenantId && it.id == teamId }
}

internal object DemoTenantSeeds {
    val tenants: List<DemoTenant> = listOf(
        DemoTenant(
            id = "tenant-tech-scaleup",
            name = "Northwind Tech Scale-up",
            region = "US-West",
            headcountBand = "250-500",
            anonymityThresholdK = 5,
            retentionDays = 90,
            legalModuleEnabled = true,
        ),
        DemoTenant(
            id = "tenant-warehouse-ops",
            name = "Harbor Warehouse Ops",
            region = "US-East",
            headcountBand = "500-1000",
            anonymityThresholdK = 8,
            retentionDays = 60,
            legalModuleEnabled = true,
        ),
        DemoTenant(
            id = "tenant-support-desk",
            name = "Brightline Support Desk",
            region = "EU-Central",
            headcountBand = "100-250",
            anonymityThresholdK = 3,
            retentionDays = 120,
            legalModuleEnabled = true,
        ),
    )

    val teams: List<DemoTeam> = listOf(
        DemoTeam(
            id = "team-platform",
            tenantId = "tenant-tech-scaleup",
            name = "Platform Engineering",
            headcount = 12,
        ),
        DemoTeam(
            id = "team-night-shift",
            tenantId = "tenant-warehouse-ops",
            name = "Night Shift A",
            headcount = 4,
        ),
        DemoTeam(
            id = "team-tier1",
            tenantId = "tenant-support-desk",
            name = "Tier-1 Support",
            headcount = 9,
        ),
    )
}
