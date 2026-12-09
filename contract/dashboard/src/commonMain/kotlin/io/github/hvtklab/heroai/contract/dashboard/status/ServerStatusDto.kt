package io.github.hvtklab.heroai.contract.dashboard.status

import io.github.hvtklab.heroai.contract.common.time.GameDate
import kotlinx.serialization.Serializable

@Serializable
data class ServerStatusDto(
    val online: Boolean,
    val activeCampaignKey: String? = null,
    val lastGameDate: GameDate? = null,
    val memoryCount: Long = 0,
)
