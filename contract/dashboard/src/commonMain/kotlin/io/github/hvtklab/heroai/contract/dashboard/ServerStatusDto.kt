package io.github.hvtklab.heroai.contract.dashboard

import io.github.hvtklab.heroai.contract.common.CampaignKey
import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.GameDate
import kotlinx.serialization.Serializable

@Serializable
data class ServerStatusDto(
    val online: Boolean,
    val activeCampaign: CampaignRef? = null,
    val activeCampaignKey: CampaignKey? = null,
    val lastGameDate: GameDate? = null,
    val activeMemoryCount: Long = 0,
)
