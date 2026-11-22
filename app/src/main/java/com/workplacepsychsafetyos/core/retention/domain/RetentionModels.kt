package com.workplacepsychsafetyos.core.retention.domain

sealed class PurgeResult {
    data object Purged : PurgeResult()
    data object LegalHoldActive : PurgeResult()
    data object NotEligible : PurgeResult()
}
