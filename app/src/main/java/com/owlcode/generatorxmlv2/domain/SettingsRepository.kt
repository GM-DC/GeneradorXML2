package com.owlcode.generatorxmlv2.domain

interface SettingsRepository {
    fun getOpenAiApiKey(): String
    fun getIaEndpoint(): String
    fun saveOpenAiApiKey(value: String)
    fun saveIaEndpoint(value: String)
}
