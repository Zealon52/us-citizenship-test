package com.usctest.app.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.usctest.app.data.OfficialsRepository
import com.usctest.app.data.SettingsRepository
import com.usctest.app.data.model.StateOfficials
import com.usctest.app.data.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate

data class ProfileUiState(
    val states: List<StateOfficials> = emptyList(),
    val selectedState: StateOfficials? = null,
    val selectedRepresentative: String? = null,
)

class ProfileViewModel(
    private val settingsRepository: SettingsRepository,
    private val officialsRepository: OfficialsRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val officialsData = officialsRepository.getOfficialsData()
            settingsRepository.settings.collect { settings ->
                val selected = settings.selectedStateCode?.let { code ->
                    officialsData.states.firstOrNull { it.stateCode.equals(code, ignoreCase = true) }
                }
                _uiState.value = _uiState.value.copy(
                    states = officialsData.states,
                    selectedState = selected,
                    selectedRepresentative = settings.selectedRepresentative,
                )
            }
        }
    }

    /** One-shot load, not a StateFlow — avoids the caller ever observing a placeholder-empty value. */
    suspend fun loadProfile(): UserProfile = settingsRepository.profile.first()

    fun save(name: String?, testDate: LocalDate?, filingDate: LocalDate?, onDone: () -> Unit) {
        viewModelScope.launch {
            settingsRepository.saveProfile(
                UserProfile(
                    name = name?.takeIf { it.isNotBlank() },
                    testDate = testDate,
                    filingDate = filingDate,
                ),
            )
            onDone()
        }
    }

    fun selectState(stateCode: String) {
        viewModelScope.launch { settingsRepository.setStateAndRepresentative(stateCode, representative = null) }
    }

    fun selectRepresentative(name: String) {
        val code = _uiState.value.selectedState?.stateCode ?: return
        viewModelScope.launch { settingsRepository.setStateAndRepresentative(code, name) }
    }
}
