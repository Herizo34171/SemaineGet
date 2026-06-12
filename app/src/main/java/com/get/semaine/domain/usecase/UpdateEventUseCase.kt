package com.get.semaine.domain.usecase

import com.get.semaine.data.model.Event
import com.get.semaine.data.repository.EventRepository
import javax.inject.Inject

class UpdateEventUseCase @Inject constructor(private val repo: EventRepository) {
    suspend operator fun invoke(event: Event) = repo.updateEvent(event)
}