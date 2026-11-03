package com.workplacepsychsafetyos.core.notification.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.notification.domain.DemoNotification
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryDemoNotificationRepositoryTest {
    @Test
    fun publish_prependsNotification() = runTest {
        val repo = InMemoryDemoNotificationRepository()
        repo.publish(DemoNotification("n1", "Pulse due", "Complete your pulse", "wpso://campaign/c1"))
        assertThat(repo.notifications.first()).hasSize(1)
        repo.clear()
        assertThat(repo.notifications.first()).isEmpty()
    }
}
