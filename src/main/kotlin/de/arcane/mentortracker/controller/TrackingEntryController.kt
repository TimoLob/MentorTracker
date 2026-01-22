package de.arcane.mentortracker.controller

import de.arcane.mentortracker.database.model.RouletteEntry
import de.arcane.mentortracker.database.repository.TrackingEntryRepository
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.Instant

@RestController
@RequestMapping("/api/v1/tracking-entry")
class TrackingEntryController(private val repository: TrackingEntryRepository) {


    data class TrackingRequest(
        val duty : String,
        val role: String,
        val wipes: Int = 0,
        val cleared: Boolean = true,
        val time : Instant?,
        val notes: String = ""
    )

    @GetMapping
    fun findAll(): List<RouletteEntry> {
        val userId = SecurityContextHolder.getContext().authentication?.let { it.principal as Long }
            ?: throw BadCredentialsException("Not authenticated.")
        return repository.findByUserId(userId)
    }

    @PostMapping
    fun createEntry(@RequestBody input: TrackingRequest) {
        val auth = SecurityContextHolder.getContext().authentication ?: throw BadCredentialsException("Not authenticated.")
        if (auth.principal == "anonymousUser") {
            throw BadCredentialsException("Not authenticated.")
        }
        val userId = auth.principal as Long
        println("Hello $userId")
        repository.save(
    RouletteEntry(
            userId = userId,
            duty = input.duty,
            role = input.role,
            wipes = input.wipes,
            cleared = input.cleared,
            timestamp = input.time ?: Instant.now(),
            notes = input.notes
        ))
    }

}