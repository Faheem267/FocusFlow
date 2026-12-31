package com.example.focusflow.feature.dashboard

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.Clock
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    clock: Clock
) : ViewModel() {

    private val _uiState = MutableStateFlow(createSampleDashboardUiState(clock))
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun onStartFocusClicked() {
        // Visual placeholder on Day 1; timer behavior arrives with the focus feature.
    }
}
