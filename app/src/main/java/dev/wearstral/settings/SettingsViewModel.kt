package dev.wearstral.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.wearstral.ui.ApiKeyState
import dev.wearstral.ui.HapticSwitch
import dev.wearstral.chat.ModelCatalog
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = SettingsRepository(app)

    val state: StateFlow<ApiKeyState> = repository.key
        .map { key -> key?.let(ApiKeyState::Set) ?: ApiKeyState.Unset }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ApiKeyState.Loading)

    val nostalgicMode: StateFlow<Boolean> = repository.nostalgicMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val model: StateFlow<String> = repository.model
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ModelCatalog.default.id)

    val hapticsEnabled: StateFlow<Boolean> = repository.hapticsEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), true)

    init {
        // keep the process-wide switch in sync so every haptic call site respects it
        viewModelScope.launch {
            repository.hapticsEnabled.collect { HapticSwitch.enabled = it }
        }
    }

    fun saveKey(value: String) = viewModelScope.launch { repository.setKey(value) }
    fun clearKey() = viewModelScope.launch { repository.clearKey() }
    fun setNostalgicMode(enabled: Boolean) =
        viewModelScope.launch { repository.setNostalgicMode(enabled) }
    fun setModel(id: String) = viewModelScope.launch { repository.setModel(id) }
    fun setHapticsEnabled(enabled: Boolean) =
        viewModelScope.launch { repository.setHapticsEnabled(enabled) }
}
