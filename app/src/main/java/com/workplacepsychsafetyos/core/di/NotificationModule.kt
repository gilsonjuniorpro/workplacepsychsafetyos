package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.notification.data.DemoNotificationRepository
import com.workplacepsychsafetyos.core.notification.data.InMemoryDemoNotificationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NotificationBindingsModule {
    @Binds
    @Singleton
    abstract fun bindDemoNotificationRepository(impl: InMemoryDemoNotificationRepository): DemoNotificationRepository
}
