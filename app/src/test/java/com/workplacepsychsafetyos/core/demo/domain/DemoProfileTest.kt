package com.workplacepsychsafetyos.core.demo.domain

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DemoProfileTest {

    @Test
    fun fromStorageKey_mapsKnownKeys() {
        assertThat(DemoProfile.fromStorageKey("employee")).isEqualTo(DemoProfile.EMPLOYEE)
        assertThat(DemoProfile.fromStorageKey("manager")).isEqualTo(DemoProfile.MANAGER)
        assertThat(DemoProfile.fromStorageKey("hr")).isEqualTo(DemoProfile.HR)
        assertThat(DemoProfile.fromStorageKey("legal")).isEqualTo(DemoProfile.LEGAL)
    }

    @Test
    fun fromStorageKey_returnsNullForUnknownOrMissing() {
        assertThat(DemoProfile.fromStorageKey(null)).isNull()
        assertThat(DemoProfile.fromStorageKey("")).isNull()
        assertThat(DemoProfile.fromStorageKey("unknown")).isNull()
    }

    @Test
    fun entries_coverFourWorkplaceRolesInOrder() {
        assertThat(DemoProfile.entries)
            .containsExactly(
                DemoProfile.EMPLOYEE,
                DemoProfile.MANAGER,
                DemoProfile.HR,
                DemoProfile.LEGAL,
            )
            .inOrder()
    }
}
