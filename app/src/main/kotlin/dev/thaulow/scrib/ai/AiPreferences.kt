package dev.thaulow.scrib.ai

import android.content.Context
import androidx.datastore.preferences.core.mutations
import androidx.datastore.preferences.core.preferencesKey
import androidx.datastore.preferences.rxjava3.RxDataStore
import androidx.datastore.preferences.rxjava3.RxPreferenceDataStoreBuilder
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Single

class AiPreferences(private val dataStore: RxDataStore<Preferences>) {

    companion object {
        private val KEY_PROVIDER = stringPreferencesKey("ai_provider")
        private val KEY_API_KEY = stringPreferencesKey("ai_api_key")
        private val KEY_MODEL = stringPreferencesKey("ai_model")

        fun create(context: Context): AiPreferences {
            val dataStore = RxPreferenceDataStoreBuilder(context, "ai_prefs").build()
            return AiPreferences(dataStore)
        }
    }

    var provider: AiProvider
        get() = dataStore.data
            .firstOrError()
            .map { it[KEY_PROVIDER]?.let { AiProvider.valueOf(it) } ?: AiProvider.OPENAI }
            .blockingGet()
        set(value) = dataStore.updateDataAsync { it[KEY_PROVIDER] = value.name }.await()

    var apiKey: String?
        get() = dataStore.data
            .firstOrError()
            .map { it[KEY_API_KEY] }
            .blockingGet()
        set(value) = dataStore.updateDataAsync {
            if (value.isNullOrBlank()) it.remove(KEY_API_KEY) else it[KEY_API_KEY] = value
        }.await()

    var model: String?
        get() = dataStore.data
            .firstOrError()
            .map { it[KEY_MODEL] }
            .blockingGet()
        set(value) = dataStore.updateDataAsync {
            if (value.isNullOrBlank()) it.remove(KEY_MODEL) else it[KEY_MODEL] = value
        }.await()

    suspend fun clear() = dataStore.updateDataAsync { it.clear() }.await()
}
