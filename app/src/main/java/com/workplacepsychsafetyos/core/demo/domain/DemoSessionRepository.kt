package com.workplacepsychsafetyos.core.demo.domain

import kotlinx.coroutines.flow.Flow

/**
 * Persists the active demo profile and org binding so the app can restore the last
 * experience after process death without requiring network or credentials.
 */
interface DemoSessionRepository {
    val activeProfile: Flow<DemoProfile?>

    val orgBinding: Flow<DemoOrgBinding>

    suspend fun selectProfile(profile: DemoProfile)

    suspend fun selectOrgBinding(binding: DemoOrgBinding)

    suspend fun clearProfile()

    suspend fun resetDemo()
}
