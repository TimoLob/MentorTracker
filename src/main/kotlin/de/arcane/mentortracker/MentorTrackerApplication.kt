package de.arcane.mentortracker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MentorTrackerApplication

fun main(args: Array<String>) {
	runApplication<MentorTrackerApplication>(*args)
}
