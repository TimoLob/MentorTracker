package de.arcane.mentortracker.database.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "roulette_entry")
data class RouletteEntry(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    @Column(name = "user_id")
    val userId: Long,
    val duty: String,
    val role: String,
    val wipes: Int,
    val cleared: Boolean,
    val timestamp: Instant,
    val notes: String
)
