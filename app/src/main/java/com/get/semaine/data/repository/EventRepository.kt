package com.get.semaine.data.repository

import com.get.semaine.data.local.dao.EventDao
import com.get.semaine.data.local.entity.EventEntity
import com.get.semaine.data.local.entity.ParticipantEntity
import com.get.semaine.data.model.Event
import com.get.semaine.data.model.Participant
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventRepository @Inject constructor(
    private val dao: EventDao
) {
    fun getAllEvents(): Flow<List<Event>> =
        dao.getAllEvents().map { entities -> entities.map { it.toDomain() } }

    suspend fun getEventById(id: Int): Event? {
        val entity = dao.getEventById(id) ?: return null
        val participants = dao.getParticipantsByEvent(id).map { it.toDomain() }
        return entity.toDomain(participants)
    }

    suspend fun addEvent(event: Event) {
        val id = dao.insertEvent(event.toEntity()).toInt()
        dao.insertParticipants(event.participants.map { it.toEntity(id) })
    }

    suspend fun updateEvent(event: Event) {
        dao.updateEvent(event.toEntity())
        dao.deleteParticipantsByEvent(event.id)
        dao.insertParticipants(event.participants.map { it.toEntity(event.id) })
    }

    suspend fun deleteEvent(event: Event) {
        dao.deleteEvent(event.toEntity())
    }

    // ---- Mappers ----
    private fun EventEntity.toDomain(
        participants: List<Participant> = emptyList()
    ) = Event(id, title, day, startTime, endTime, location, description, imageUrl, participants)

    private fun ParticipantEntity.toDomain() =
        Participant(id, fullName, phone, email, profession)

    private fun Event.toEntity() =
        EventEntity(id, title, day, startTime, endTime, location, description, imageUrl)

    private fun Participant.toEntity(eventId: Int) =
        ParticipantEntity(id, eventId, fullName, phone, email, profession)
}