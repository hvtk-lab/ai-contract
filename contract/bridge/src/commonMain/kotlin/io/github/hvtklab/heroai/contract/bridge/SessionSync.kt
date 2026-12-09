package io.github.hvtklab.heroai.contract.bridge

import io.github.hvtklab.heroai.contract.common.CampaignKey
import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.HeroRef
import kotlinx.serialization.Serializable

@Serializable
data class SessionSyncRequest(
    val schemaVersion: Int = 1,
    val campaign: CampaignRef,
    val currentDate: GameDate,
    val playerHero: HeroRef,
)

@Serializable
data class SessionSyncResponse(
    val campaignKey: CampaignKey,
    val rewoundFromDay: Int? = null,
    val serverVersion: String,
)
