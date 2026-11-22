package com.workplacepsychsafetyos.core.demo.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.workplacepsychsafetyos.core.demo.domain.DemoOrgBinding
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoSessionPreferencesDataSource @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {
    val activeProfileKey: Flow<String?> = dataStore.data.map { preferences ->
        preferences[Keys.ACTIVE_PROFILE]
    }

    val orgBinding: Flow<DemoOrgBinding> = dataStore.data.map { preferences ->
        val tenantId = preferences[Keys.ACTIVE_TENANT] ?: DemoOrgBinding.DEFAULT.tenantId
        val teamId = preferences[Keys.ACTIVE_TEAM] ?: DemoOrgBinding.DEFAULT.teamId
        DemoOrgBinding(tenantId = tenantId, teamId = teamId)
    }

    suspend fun setActiveProfileKey(key: String) {
        dataStore.edit { preferences ->
            preferences[Keys.ACTIVE_PROFILE] = key
        }
    }

    suspend fun setOrgBinding(binding: DemoOrgBinding) {
        dataStore.edit { preferences ->
            preferences[Keys.ACTIVE_TENANT] = binding.tenantId
            preferences[Keys.ACTIVE_TEAM] = binding.teamId
        }
    }

    suspend fun clearActiveProfileKey() {
        dataStore.edit { preferences ->
            preferences.remove(Keys.ACTIVE_PROFILE)
        }
    }

    suspend fun clearOrgBinding() {
        dataStore.edit { preferences ->
            preferences.remove(Keys.ACTIVE_TENANT)
            preferences.remove(Keys.ACTIVE_TEAM)
        }
    }

    private object Keys {
        val ACTIVE_PROFILE = stringPreferencesKey("demo_active_profile")
        val ACTIVE_TENANT = stringPreferencesKey("demo_active_tenant")
        val ACTIVE_TEAM = stringPreferencesKey("demo_active_team")
    }
}
