package com.workplacepsychsafetyos.core.playbook.data

import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import com.workplacepsychsafetyos.core.playbook.domain.CoachingPlaybook
import com.workplacepsychsafetyos.core.playbook.domain.EducationModule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

interface PlaybookRepository {
    fun observeModules(role: DemoProfile): Flow<List<EducationModule>>
    fun observePlaybooks(): Flow<List<CoachingPlaybook>>
}

@Singleton
class InMemoryPlaybookRepository @Inject constructor() : PlaybookRepository {
    override fun observeModules(role: DemoProfile): Flow<List<EducationModule>> = flowOf(
        listOf(
            EducationModule("edu-psych-safety", "Psychological safety basics", "What makes teams feel safe to speak up.", setOf(DemoProfile.EMPLOYEE, DemoProfile.MANAGER, DemoProfile.HR, DemoProfile.LEGAL)),
            EducationModule("edu-speak-up", "Speak-up practices", "How to raise concerns without fear.", setOf(DemoProfile.EMPLOYEE, DemoProfile.MANAGER)),
            EducationModule("edu-manager-response", "Manager response", "Coaching moves after elevated signals.", setOf(DemoProfile.MANAGER, DemoProfile.HR)),
            EducationModule("edu-anti-retaliation", "Anti-retaliation", "Protecting people who speak up.", setOf(DemoProfile.MANAGER, DemoProfile.HR, DemoProfile.LEGAL)),
        ).filter { role in it.roles }
    )

    override fun observePlaybooks(): Flow<List<CoachingPlaybook>> = flowOf(
        listOf(
            CoachingPlaybook("pb-burnout", "Burnout coaching", listOf("Acknowledge load", "Ask about recovery", "Offer workload options")),
            CoachingPlaybook("pb-retaliation", "Retaliation fear", listOf("Reaffirm non-retaliation", "Invite private channels", "Document follow-up")),
        )
    )
}
