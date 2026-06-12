package com.get.semaine.domain.usecase

import com.get.semaine.data.model.Event
import com.get.semaine.data.repository.EventRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEventsUseCase @Inject constructor(private val repo: EventRepository) {
    operator fun invoke(): Flow<List<Event>> = repo.getAllEvents()
}