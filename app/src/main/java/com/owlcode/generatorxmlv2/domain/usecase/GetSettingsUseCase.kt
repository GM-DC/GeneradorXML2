package com.owlcode.generatorxmlv2.domain.usecase

import com.owlcode.generatorxmlv2.domain.SettingsRepository
import javax.inject.Inject

class GetSettingsUseCase @Inject constructor(
    private val repo: SettingsRepository
) {
    data class Result(val apiKey: String, val endpoint: String)
    operator fun invoke(): Result = Result(
        apiKey = repo.getOpenAiApiKey(),
        endpoint = repo.getIaEndpoint()
    )
}
