package com.workplacepsychsafetyos.core.notification.data

import com.workplacepsychsafetyos.core.notification.domain.DemoNotification
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

interface DemoNotificationRepository {
    val notifications: Flow<List<DemoNotification>>
    fun publish(notification: DemoNotification)
    fun clear()
}

@Singleton
class InMemoryDemoNotificationRepository @Inject constructor() : DemoNotificationRepository {
    private val items = MutableStateFlow<List<DemoNotification>>(emptyList())
    override val notifications = items.asStateFlow()
    override fun publish(notification: DemoNotification) {
        items.value = listOf(notification) + items.value
    }
    override fun clear() {
        items.value = emptyList()
    }
}
