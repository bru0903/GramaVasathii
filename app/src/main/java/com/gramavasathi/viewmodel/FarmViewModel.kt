package com.gramavasathi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramavasathi.data.model.*
import com.gramavasathi.data.repository.FarmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ─── UI State ─────────────────────────────────────────────────────────────────
data class FarmUiState(
    val farms: List<FarmStay> = emptyList(),
    val filteredFarms: List<FarmStay> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null,
    val selectedFilter: String = "All",
    val searchQuery: String = ""
)

data class HostUiState(
    val checklist: List<ChecklistItem> = defaultChecklist(),
    val score: Int = 0,
    val scoreLevel: String = "Beginner"
)

data class BookingUiState(
    val selectedFarm: FarmStay? = null,
    val checkInDate: String = "",
    val checkOutDate: String = "",
    val guestCount: Int = 2,
    val mealPreference: String = "Full board – local home cooking",
    val specialRequests: String = "",
    val isSubmitting: Boolean = false,
    val bookingConfirmed: Boolean = false,
    val errorMessage: String? = null
)

// ─── ViewModel ────────────────────────────────────────────────────────────────
class FarmViewModel : ViewModel() {

    private val repository = FarmRepository()

    // Farm state
    private val _farmUiState = MutableStateFlow(FarmUiState())
    val farmUiState: StateFlow<FarmUiState> = _farmUiState.asStateFlow()

    // Host checklist state
    private val _hostUiState = MutableStateFlow(HostUiState())
    val hostUiState: StateFlow<HostUiState> = _hostUiState.asStateFlow()

    // Booking state
    private val _bookingUiState = MutableStateFlow(BookingUiState())
    val bookingUiState: StateFlow<BookingUiState> = _bookingUiState.asStateFlow()

    init { loadFarms() }

    // ── Farm Loading ──────────────────────────────────────────────────────────
    fun loadFarms() {
        viewModelScope.launch {
            _farmUiState.value = _farmUiState.value.copy(isLoading = true)
            repository.getFarmStays().onSuccess { farms ->
                _farmUiState.value = _farmUiState.value.copy(
                    farms = farms,
                    filteredFarms = farms,
                    isLoading = false
                )
            }.onFailure { error ->
                _farmUiState.value = _farmUiState.value.copy(
                    isLoading = false,
                    error = error.message
                )
            }
        }
    }

    fun setFilter(filter: String) {
        val farms = _farmUiState.value.farms
        val query = _farmUiState.value.searchQuery
        val filtered = applyFilter(farms, filter, query)
        _farmUiState.value = _farmUiState.value.copy(
            selectedFilter = filter,
            filteredFarms = filtered
        )
    }

    fun setSearchQuery(query: String) {
        val farms = _farmUiState.value.farms
        val filter = _farmUiState.value.selectedFilter
        val filtered = applyFilter(farms, filter, query)
        _farmUiState.value = _farmUiState.value.copy(
            searchQuery = query,
            filteredFarms = filtered
        )
    }

    private fun applyFilter(farms: List<FarmStay>, filter: String, query: String): List<FarmStay> {
        return farms.filter { farm ->
            val matchesFilter = filter == "All" || farm.activities.contains(filter)
            val matchesQuery = query.isBlank() ||
                farm.name.contains(query, ignoreCase = true) ||
                farm.village.contains(query, ignoreCase = true) ||
                farm.district.contains(query, ignoreCase = true)
            matchesFilter && matchesQuery
        }
    }

    // ── Host Checklist ────────────────────────────────────────────────────────
    fun toggleChecklistItem(itemId: String) {
        val updatedList = _hostUiState.value.checklist.map { item ->
            if (item.id == itemId) item.copy(isChecked = !item.isChecked) else item
        }
        val checkedCount = updatedList.count { it.isChecked }
        val total = updatedList.size
        val score = ((checkedCount.toFloat() / total) * 100).toInt()
        val level = when {
            score < 30 -> "Beginner"
            score < 60 -> "Growing"
            score < 90 -> "Ready"
            else       -> "Certified Host"
        }
        _hostUiState.value = _hostUiState.value.copy(
            checklist = updatedList,
            score = score,
            scoreLevel = level
        )
    }

    // ── Booking ───────────────────────────────────────────────────────────────
    fun selectFarm(farm: FarmStay) {
        _bookingUiState.value = _bookingUiState.value.copy(selectedFarm = farm)
    }

    fun updateCheckIn(date: String) {
        _bookingUiState.value = _bookingUiState.value.copy(checkInDate = date)
    }

    fun updateCheckOut(date: String) {
        _bookingUiState.value = _bookingUiState.value.copy(checkOutDate = date)
    }

    fun updateGuestCount(count: Int) {
        _bookingUiState.value = _bookingUiState.value.copy(guestCount = count.coerceIn(1, 6))
    }

    fun updateMealPreference(pref: String) {
        _bookingUiState.value = _bookingUiState.value.copy(mealPreference = pref)
    }

    fun updateSpecialRequests(req: String) {
        _bookingUiState.value = _bookingUiState.value.copy(specialRequests = req)
    }

    fun submitBooking() {
        val state = _bookingUiState.value
        if (state.checkInDate.isBlank() || state.selectedFarm == null) {
            _bookingUiState.value = state.copy(errorMessage = "Please select a farm and check-in date.")
            return
        }
        viewModelScope.launch {
            _bookingUiState.value = state.copy(isSubmitting = true)
            val booking = Booking(
                farmId = state.selectedFarm.id,
                farmName = state.selectedFarm.name,
                checkInDate = state.checkInDate,
                checkOutDate = state.checkOutDate,
                guestCount = state.guestCount,
                mealPreference = state.mealPreference,
                specialRequests = state.specialRequests,
                totalPrice = state.selectedFarm.pricePerNight * 2
            )
            repository.saveBooking(booking).onSuccess {
                _bookingUiState.value = _bookingUiState.value.copy(
                    isSubmitting = false,
                    bookingConfirmed = true
                )
            }.onFailure { error ->
                _bookingUiState.value = _bookingUiState.value.copy(
                    isSubmitting = false,
                    errorMessage = error.message
                )
            }
        }
    }

    fun resetBooking() {
        _bookingUiState.value = BookingUiState()
    }
}
