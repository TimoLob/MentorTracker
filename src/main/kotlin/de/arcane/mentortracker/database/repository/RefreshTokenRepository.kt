package de.arcane.mentortracker.database.repository

import de.arcane.mentortracker.database.model.RefreshToken
import org.springframework.data.jpa.repository.JpaRepository
import java.time.Instant

interface RefreshTokenRepository : JpaRepository<RefreshToken, Long> {
    fun findByUserIdAndHashedTokenAndExpiresAtAfter(userId: Long, hashedToken: String, now: Instant): RefreshToken?
    fun deleteByUserIdAndHashedToken(userId: Long, hashedToken: String)
}