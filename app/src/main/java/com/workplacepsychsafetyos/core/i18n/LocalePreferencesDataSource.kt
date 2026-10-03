package com.workplacepsychsafetyos.core.i18n

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalePreferencesDataSource @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {
    val localeTag: Flow<String> = dataStore.data.map { it[Keys.LOCALE] ?: AppLocale.SYSTEM.tag }

    suspend fun setLocaleTag(tag: String) {
        dataStore.edit { it[Keys.LOCALE] = tag }
    }

    private object Keys {
        val LOCALE = stringPreferencesKey("demo_locale_tag")
    }
}
