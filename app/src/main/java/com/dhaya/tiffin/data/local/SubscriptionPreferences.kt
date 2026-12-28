
package com.dhaya.tiffin.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore(
    name = "tiffin_preferences"
)

class SubscriptionPreferences(
    private val context: Context
) {

    companion object {
        private val LAUNCH_COUNT = intPreferencesKey("launch_count")
        private val IS_PAID = booleanPreferencesKey("is_paid")
        private val TRIAL_START_TIME = longPreferencesKey("trial_start_time")
    }

    suspend fun recordLaunch(): Int {
        var updatedCount = 0

        context.dataStore.edit { preferences ->
            val currentCount = preferences[LAUNCH_COUNT] ?: 0
            updatedCount = currentCount + 1
            preferences[LAUNCH_COUNT] = updatedCount
        }

        return updatedCount
    }

    suspend fun hasPaid(): Boolean {
        val preferences = context.dataStore.data.first()
        return preferences[IS_PAID] ?: false
    }

    suspend fun markAsPaid() {
        context.dataStore.edit { preferences ->
            preferences[IS_PAID] = true
            preferences[TRIAL_START_TIME] = System.currentTimeMillis()
        }
    }

    suspend fun getTrialStartTime(): Long? {
        val preferences = context.dataStore.data.first()
        return preferences[TRIAL_START_TIME]
    }
}
