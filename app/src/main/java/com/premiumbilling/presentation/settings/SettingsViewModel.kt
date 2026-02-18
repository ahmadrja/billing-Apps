package com.premiumbilling.presentation.settings

import androidx.lifecycle.ViewModel
import com.premiumbilling.core.security.SecurePrefs
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val securePrefs: SecurePrefs
) : ViewModel() {

    private val _autoSyncEnabled = MutableStateFlow(securePrefs.isAutoSyncEnabled())
    val autoSyncEnabled: StateFlow<Boolean> = _autoSyncEnabled

    fun setAutoSync(enabled: Boolean) {
        securePrefs.setAutoSyncEnabled(enabled)
        _autoSyncEnabled.value = enabled
    }
}
