package com.workplacepsychsafetyos.core.playbook.domain

import com.workplacepsychsafetyos.core.demo.domain.DemoProfile

data class EducationModule(
    val id: String,
    val title: String,
    val summary: String,
    val roles: Set<DemoProfile>,
)

data class CoachingPlaybook(
    val id: String,
    val title: String,
    val talkingPoints: List<String>,
)
