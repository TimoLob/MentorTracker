package de.arcane.mentortracker.database.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.springframework.stereotype.Indexed
import java.time.Instant

@Entity
@Table(name = "refresh_token")
data class RefreshToken(
    @Column(name = "user_id")
    val userId: Long,
    @Column(name = "expires_at")
    val expiresAt : Instant,
    @Column(name = "created_at")
    val createdAt : Instant = Instant.now(),
    @Column(name = "hashed_token")
    val hashedToken: String,
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
)
