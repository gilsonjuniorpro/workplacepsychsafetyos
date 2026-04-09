package com.workplacepsychsafetyos.core.demo.fakes

import com.workplacepsychsafetyos.core.demo.domain.DemoOrgBinding
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeDemoSessionRepository(
    initialProfile: DemoProfile? = null,
    initialOrgBinding: DemoOrgBinding = DemoOrgBinding.DEFAULT,
) : DemoSessionRepository {
    private val profile = MutableStateFlow(initialProfile)
    private val binding = MutableStateFlow(initialOrgBinding)
    var resetCalls: Int = 0
        private set

    override val activeProfile = profile.asStateFlow()

    override val orgBinding = binding.asStateFlow()

    override suspend fun selectProfile(profile: DemoProfile) {
        this.profile.value = profile
    }

    override suspend fun selectOrgBinding(binding: DemoOrgBinding) {
        this.binding.value = binding
    }

    override suspend fun clearProfile() {
        profile.value = null
    }

    override suspend fun resetDemo() {
        resetCalls += 1
        profile.value = null
        binding.value = DemoOrgBinding.DEFAULT
    }
}
