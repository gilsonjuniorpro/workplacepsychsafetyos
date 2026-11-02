package com.workplacepsychsafetyos.core.navigation

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class WpsoDeepLinksTest {
    @Test
    fun builders_useWpsoScheme() {
        assertThat(WpsoDeepLinks.case("case-1")).isEqualTo("wpso://case/case-1")
        assertThat(WpsoDeepLinks.campaign("campaign-tech-weekly")).isEqualTo("wpso://campaign/campaign-tech-weekly")
        assertThat(WpsoDeepLinks.signal("risk-burnout")).isEqualTo("wpso://signal/risk-burnout")
    }
}
