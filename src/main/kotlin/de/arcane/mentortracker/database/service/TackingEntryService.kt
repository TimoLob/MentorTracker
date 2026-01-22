package de.arcane.mentortracker.database.service

import de.arcane.mentortracker.database.model.RouletteEntry
import de.arcane.mentortracker.database.repository.TrackingEntryRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class TackingEntryService(private val repository: TrackingEntryRepository) {
    fun getEntryById(id: Long): RouletteEntry? = repository.findByIdOrNull(id)
    fun getEntriesByUserId(userId: Long) : List<RouletteEntry> = repository.findByUserId(userId)
    fun create(rouletteEntry: RouletteEntry): RouletteEntry = repository.save(rouletteEntry)

}