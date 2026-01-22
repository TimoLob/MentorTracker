package de.arcane.mentortracker.database.repository

import de.arcane.mentortracker.database.model.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {
    fun findByUsername(username: String): User?
}