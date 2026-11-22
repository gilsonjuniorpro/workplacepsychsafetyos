package com.workplacepsychsafetyos.core.directory.data

import com.workplacepsychsafetyos.core.demo.DemoNetworkSimulator
import com.workplacepsychsafetyos.core.directory.domain.DirectorySyncState
import com.workplacepsychsafetyos.core.directory.domain.DirectorySyncStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

interface DirectorySyncRepository {
    val state: Flow<DirectorySyncState>
    suspend fun sync()
}

@Singleton
class InMemoryDirectorySyncRepository @Inject constructor(
    private val networkSimulator: DemoNetworkSimulator,
) : DirectorySyncRepository {
    private val _state = MutableStateFlow(
        DirectorySyncState(DirectorySyncStatus.SYNCED, "Directory synced")
    )
    override val state = _state.asStateFlow()

    override suspend fun sync() {
        _state.value = DirectorySyncState(DirectorySyncStatus.PENDING, "Directory sync pending")
        delay(networkSimulator.latencyMillis)
        _state.value = if (networkSimulator.forceFailure) {
            DirectorySyncState(DirectorySyncStatus.FAILED, "Directory sync failed (simulated)")
        } else {
            DirectorySyncState(DirectorySyncStatus.SYNCED, "Directory synced")
        }
    }
}
