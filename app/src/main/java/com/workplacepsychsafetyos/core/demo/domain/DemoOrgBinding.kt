package com.workplacepsychsafetyos.core.demo.domain

/**
 * Active demo tenant/team binding shared across the four role experiences.
 */
data class DemoOrgBinding(
    val tenantId: String,
    val teamId: String,
) {
    companion object {
        val DEFAULT = DemoOrgBinding(
            tenantId = "tenant-tech-scaleup",
            teamId = "team-platform",
        )
    }
}
