package com.get.semaine.data.local.dao

import androidx.room.*
import com.get.semaine.data.local.entity.EventEntity
import com.get.semaine.data.local.entity.ParticipantEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {

    @Query("SELECT * FROM events ORDER BY CASE day " +
        "WHEN 'Lundi' THEN 1 WHEN 'Mardi' THEN 2 WHEN 'Mercredi' THEN 3 " +
        "WHEN 'Jeudi' THEN 4 WHEN 'Vendredi' THEN 5 END, startTime ASC")
    fun getAllEvents(): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE id = :id")
    suspend fun getEventById(id: Int): EventEntity?

    @Query("SELECT * FROM participants WHERE eventId = :eventId")
    suspend fun getParticipantsByEvent(eventId: Int): List<ParticipantEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: EventEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertParticipants(participants: List<ParticipantEntity>)

    @Update
    suspend fun updateEvent(event: EventEntity)

    @Delete
    suspend fun deleteEvent(event: EventEntity)

    @Query("DELETE FROM participants WHERE eventId = :eventId")
    suspend fun deleteParticipantsByEvent(eventId: Int)
}