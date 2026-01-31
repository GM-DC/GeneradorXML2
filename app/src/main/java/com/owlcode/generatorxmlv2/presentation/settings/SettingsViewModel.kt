package com.owlcode.generatorxmlv2.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.owlcode.generatorxmlv2.domain.usecase.GetSettingsUseCase
import com.owlcode.generatorxmlv2.domain.usecase.SaveSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val getSettings: GetSettingsUseCase,
    private val saveSettings: SaveSettingsUseCase
) : ViewModel() {

    data class UiState(
        val apiKey: String = "",
        val endpoint: String = "",
        val saved: Boolean = false
    )

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state

    fun load() {
        val result = getSettings()
        _state.value = _state.value.copy(apiKey = result.apiKey, endpoint = result.endpoint, saved = false)
    }

    fun onApiKeyChange(value: String) {
        _state.value = _state.value.copy(apiKey = value, saved = false)
    }

    fun onEndpointChange(value: String) {
        _state.value = _state.value.copy(endpoint = value, saved = false)
    }

    fun onSave() {
        viewModelScope.launch {
            saveSettings(_state.value.apiKey, _state.value.endpoint)
            _state.value = _state.value.copy(saved = true)
        }
    }
}
