package com.owlcode.generatorxmlv2.data

import android.content.Context
import com.owlcode.generatorxmlv2.domain.SettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

private const val PREFS_NAME = "app_prefs"
private const val KEY_OPENAI_API = "OPENAI_API_KEY"
private const val KEY_IA_ENDPOINT = "IA_ENDPOINT"

class SettingsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : SettingsRepository {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun getOpenAiApiKey(): String = prefs.getString(KEY_OPENAI_API, "") ?: ""
    override fun getIaEndpoint(): String = prefs.getString(KEY_IA_ENDPOINT, "") ?: ""

    override fun saveOpenAiApiKey(value: String) {
        prefs.edit().putString(KEY_OPENAI_API, value).apply()
    }
    override fun saveIaEndpoint(value: String) {
        prefs.edit().putString(KEY_IA_ENDPOINT, value).apply()
    }
}
