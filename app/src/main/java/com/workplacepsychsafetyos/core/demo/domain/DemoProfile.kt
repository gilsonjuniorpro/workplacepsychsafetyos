package com.workplacepsychsafetyos.core.demo.domain

/**
 * Demo workplace roles that share the same per-tenant mock source of truth.
 * Employee submits pulses; Manager sees aggregates; HR manages cases; Legal reviews holds.
 */
enum class DemoProfile(val storageKey: String) {
    EMPLOYEE("employee"),
    MANAGER("manager"),
    HR("hr"),
    LEGAL("legal");

    companion object {
        fun fromStorageKey(key: String?): DemoProfile? =
            entries.firstOrNull { it.storageKey == key }
    }
}
