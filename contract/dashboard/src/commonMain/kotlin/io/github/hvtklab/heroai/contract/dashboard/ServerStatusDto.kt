package io.github.hvtklab.heroai.contract.dashboard

import io.github.hvtklab.heroai.contract.common.GameDate
import kotlinx.serialization.Serializable

@Serializable
data class ServerStatusDto(
    val online: Boolean,
    val activeCampaignKey: String? = null,
    val lastGameDate: GameDate? = null,
    val memoryCount: Long = 0,
)
