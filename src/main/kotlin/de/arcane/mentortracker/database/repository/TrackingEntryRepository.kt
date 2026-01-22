package de.arcane.mentortracker.database.repository

import de.arcane.mentortracker.database.model.RouletteEntry
import org.springframework.data.jpa.repository.JpaRepository

interface TrackingEntryRepository : JpaRepository<RouletteEntry, Long> {
    fun findByUserId(userId: Long): List<RouletteEntry>
}