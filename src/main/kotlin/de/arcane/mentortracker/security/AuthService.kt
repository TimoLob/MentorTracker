package de.arcane.mentortracker.security

import de.arcane.mentortracker.database.model.RefreshToken
import de.arcane.mentortracker.database.model.User
import de.arcane.mentortracker.database.repository.RefreshTokenRepository
import de.arcane.mentortracker.database.repository.UserRepository
import jakarta.transaction.Transactional
import org.antlr.v4.runtime.Token
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.stereotype.Service
import java.security.MessageDigest
import java.time.Instant
import java.util.Base64

@Service
class AuthService(
    private val jwtService: JwtService,
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val refreshTokenRepository: RefreshTokenRepository
) {

    data class TokenPair(
        val accessToken: String,
        val refreshToken: String
    )

    fun register(username: String, password: String): User {
        return userRepository.save(User(
            username = username,
            passwordHash = passwordEncoder.encode(password),
        ))
    }
    fun login(username: String, password: String): TokenPair {
        val user = userRepository.findByUsername(username)
            ?: throw BadCredentialsException("Invalid credentials.")
        if(!passwordEncoder.matches(password, user.passwordHash)) {
            throw BadCredentialsException("Invalid credentials.")
        }
        val newAccessToken = jwtService.generateAccessToken(user.id)
        val newRefreshToken = jwtService.generateRefreshToken(user.id)

        storeRefreshToken(user.id, newRefreshToken)

        return TokenPair(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken
        )
    }


    @Transactional
    fun refresh(refreshToken: String): TokenPair{
        if (!jwtService.validateRefreshToken(refreshToken)) {
            throw IllegalArgumentException("Invalid refresh token.")
        }
        val userId = jwtService.getUserIdFromToken(refreshToken)
        val user = userRepository.findById(userId).orElseThrow {
            IllegalArgumentException("Invalid refresh token.")
        }
        val hashed = hashToken(refreshToken)
        refreshTokenRepository.findByUserIdAndHashedTokenAndExpiresAtAfter(user.id, hashed, Instant.now())
            ?: throw IllegalArgumentException("Invalid refresh token.")

        refreshTokenRepository.deleteByUserIdAndHashedToken(user.id, hashed)

        val newAccessToken = jwtService.generateAccessToken(user.id)
        val newRefreshToken = jwtService.generateRefreshToken(user.id)

        storeRefreshToken(user.id, newRefreshToken)
        return TokenPair(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken
        )
    }

    private fun storeRefreshToken(userId: Long, rawRefreshToken : String) {
        val hashed = hashToken(rawRefreshToken)
        val expiryMs = jwtService.refreshTokenValidityMs
        val now = Instant.now()
        val expiresAt = now.plusMillis(expiryMs)
        refreshTokenRepository.save(
            RefreshToken(
                userId = userId,
                expiresAt = expiresAt,
                createdAt = now,
                hashedToken = hashed,
            )
        )

    }

    private fun hashToken(rawRefreshToken: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(rawRefreshToken.toByteArray())
        return Base64.getEncoder().encodeToString(hashBytes)
    }
}