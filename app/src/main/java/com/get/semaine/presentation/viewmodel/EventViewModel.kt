package com.get.semaine.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.get.semaine.data.model.Event
import com.get.semaine.data.model.Participant
import com.get.semaine.data.repository.EventRepository
import com.get.semaine.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

// ── UI State ────────────────────────────────────────────────────────────────
data class EventUiState(
    val events: List<Event> = emptyList(),
    val isAdmin: Boolean = false,
    val isLoading: Boolean = false,
    val selectedEvent: Event? = null,
    val errorMessage: String? = null,
    val showAddDialog: Boolean = false,
    val showEditDialog: Boolean = false,
    val showDeleteDialog: Boolean = false,
    val eventToEdit: Event? = null,
    val eventToDelete: Event? = null
)

@HiltViewModel
class EventViewModel @Inject constructor(
    private val getEventsUseCase: GetEventsUseCase,
    private val addEventUseCase: AddEventUseCase,
    private val updateEventUseCase: UpdateEventUseCase,
    private val deleteEventUseCase: DeleteEventUseCase,
    private val repository: EventRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EventUiState())
    val uiState: StateFlow<EventUiState> = _uiState.asStateFlow()

    // Événements groupés par jour
    val eventsByDay: StateFlow<Map<String, List<Event>>> =
        getEventsUseCase()
            .map { events ->
                val order = listOf("Lundi","Mardi","Mercredi","Jeudi","Vendredi")
                events.groupBy { it.day }
                    .toSortedMap(compareBy { order.indexOf(it) })
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    init {
        loadEvents()
    }

    private fun loadEvents() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getEventsUseCase()
                .catch { e -> _uiState.update { it.copy(errorMessage = e.message, isLoading = false) } }
                .collect { events ->
                    _uiState.update { it.copy(events = events, isLoading = false) }
                }
        }
    }

    // ── Auth ────────────────────────────────────────────────────────────────
    fun login(username: String, password: String): Boolean {
        // Simulation : admin/admin123
        val success = username == "admin" && password == "admin123"
        if (success) _uiState.update { it.copy(isAdmin = true) }
        return success
    }

    fun logout() = _uiState.update { it.copy(isAdmin = false) }

    // ── Sélection ────────────────────────────────────────────────────────────
    fun selectEvent(event: Event) {
        viewModelScope.launch {
            val full = repository.getEventById(event.id) ?: event
            _uiState.update { it.copy(selectedEvent = full) }
        }
    }

    fun clearSelection() = _uiState.update { it.copy(selectedEvent = null) }

    // ── Dialogs ──────────────────────────────────────────────────────────────
    fun showAddDialog() = _uiState.update { it.copy(showAddDialog = true) }
    fun hideAddDialog() = _uiState.update { it.copy(showAddDialog = false) }

    fun showEditDialog(event: Event) =
        _uiState.update { it.copy(showEditDialog = true, eventToEdit = event) }
    fun hideEditDialog() =
        _uiState.update { it.copy(showEditDialog = false, eventToEdit = null) }

    fun showDeleteDialog(event: Event) =
        _uiState.update { it.copy(showDeleteDialog = true, eventToDelete = event) }
    fun hideDeleteDialog() =
        _uiState.update { it.copy(showDeleteDialog = false, eventToDelete = null) }

    // ── CRUD ──────────────────────────────────────────────────────────────────
    fun addEvent(
        title: String, day: String, startTime: String,
        endTime: String, location: String, description: String
    ) {
        viewModelScope.launch {
            val event = Event(
                title = title, day = day, startTime = startTime,
                endTime = endTime, location = location, description = description
            )
            addEventUseCase(event)
            hideAddDialog()
        }
    }

    fun updateEvent(
        id: Int, title: String, day: String, startTime: String,
        endTime: String, location: String, description: String,
        participants: List<Participant> = emptyList()
    ) {
        viewModelScope.launch {
            val event = Event(
                id = id, title = title, day = day, startTime = startTime,
                endTime = endTime, location = location, description = description,
                participants = participants
            )
            updateEventUseCase(event)
            hideEditDialog()
        }
    }

    fun deleteEvent() {
        viewModelScope.launch {
            _uiState.value.eventToDelete?.let {
                deleteEventUseCase(it)
            }
            hideDeleteDialog()
        }
    }

    fun clearError() = _uiState.update { it.copy(errorMessage = null) }
}