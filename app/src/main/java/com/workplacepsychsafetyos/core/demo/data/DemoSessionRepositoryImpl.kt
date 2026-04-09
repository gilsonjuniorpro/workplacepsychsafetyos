package com.workplacepsychsafetyos.core.demo.data

import com.workplacepsychsafetyos.core.demo.domain.DemoOrgBinding
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoSessionRepositoryImpl @Inject constructor(
    private val dataSource: DemoSessionPreferencesDataSource,
) : DemoSessionRepository {
    override val activeProfile: Flow<DemoProfile?> =
        dataSource.activeProfileKey.map(DemoProfile::fromStorageKey)

    override val orgBinding: Flow<DemoOrgBinding> = dataSource.orgBinding

    override suspend fun selectProfile(profile: DemoProfile) {
        dataSource.setActiveProfileKey(profile.storageKey)
    }

    override suspend fun selectOrgBinding(binding: DemoOrgBinding) {
        dataSource.setOrgBinding(binding)
    }

    override suspend fun clearProfile() {
        dataSource.clearActiveProfileKey()
    }

    override suspend fun resetDemo() {
        // Seeded mock stores will join this reset path as they land.
        dataSource.clearActiveProfileKey()
        dataSource.clearOrgBinding()
    }
}
