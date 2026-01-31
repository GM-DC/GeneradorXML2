package com.owlcode.generatorxmlv2.domain.usecase

import com.owlcode.generatorxmlv2.domain.SettingsRepository
import javax.inject.Inject

class SaveSettingsUseCase @Inject constructor(
    private val repo: SettingsRepository
) {
    operator fun invoke(apiKey: String, endpoint: String) {
        repo.saveOpenAiApiKey(apiKey)
        repo.saveIaEndpoint(endpoint)
    }
}
