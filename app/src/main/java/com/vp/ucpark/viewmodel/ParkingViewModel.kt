package com.vp.ucpark.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vp.ucpark.data.remote.ServiceLocator
import com.vp.ucpark.data.repository.ParkingRepository
import com.vp.ucpark.model.ParkingSlot
import com.vp.ucpark.util.ApiResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class ParkingUiState(
    val isLoading: Boolean = true,
    val slots: List<ParkingSlot> = emptyList(),
    val errorMessage: String? = null
) {
    val emptyCount: Int get() = slots.count { !it.isOccupied }
    val occupiedCount: Int get() = slots.count { it.isOccupied }
    val totalCount: Int get() = slots.size
}

class ParkingViewModel(
    private val repository: ParkingRepository = ServiceLocator.parkingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ParkingUiState())
    val uiState: StateFlow<ParkingUiState> = _uiState.asStateFlow()

    init {
        startAutoRefresh()
    }

    fun loadSlots() {
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch { fetchSlots() }
    }

    private fun startAutoRefresh() {
        viewModelScope.launch {
            while (true) {
                fetchSlots()
                delay(5000)
            }
        }
    }

    private suspend fun fetchSlots() {
        when (val result = repository.getSlots()) {
            is ApiResult.Success -> {
                _uiState.value = ParkingUiState(
                    isLoading = false,
                    slots = result.data,
                    errorMessage = null
                )
            }
            is ApiResult.Error -> {
                _uiState.update { it.copy(isLoading = false, errorMessage = result.message) }
            }
        }
    }
}
