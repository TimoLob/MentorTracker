package de.arcane.mentortracker.controller

import de.arcane.mentortracker.database.model.RouletteEntry
import de.arcane.mentortracker.security.AuthService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController(
    private val authService: AuthService,

) {
    data class AuthReqeust(val username: String, val password: String)
    data class RefreshReqeust(val refreshToken: String)

    @PostMapping("/register")
    fun register(@RequestBody body: AuthReqeust) {
        authService.register(body.username, body.password)
    }

    @PostMapping("/login")
    fun login(@RequestBody body: AuthReqeust): AuthService.TokenPair {
        return authService.login(body.username, body.password)
    }

    @PostMapping("/refresh")
    fun refresh(@RequestBody body: RefreshReqeust) :AuthService.TokenPair {
        return authService.refresh(body.refreshToken)
    }
}