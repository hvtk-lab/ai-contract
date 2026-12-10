package io.github.hvtklab.heroai.contract.dashboard

import io.github.hvtklab.heroai.contract.common.GameDate
import kotlinx.serialization.Serializable

@Serializable
data class SocialEventDto(
    val id: Long,
    val date: GameDate,
    val category: String,
    val description: String,
)