package com.museoppo

enum class CompanionMood {
    IDLE,
    LISTENING,
    THINKING,
    SMS,
    INTERACT
}

data class CompanionState(
    val mood: CompanionMood = CompanionMood.IDLE,
    val status: String = "Pronto",
    val hunger: Int = 80,
    val happiness: Int = 80
)
