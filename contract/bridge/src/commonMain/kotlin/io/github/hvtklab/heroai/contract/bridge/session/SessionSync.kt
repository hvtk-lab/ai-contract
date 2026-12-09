package io.github.hvtklab.heroai.contract.bridge.session

import io.github.hvtklab.heroai.contract.common.identity.CampaignIdentity
import io.github.hvtklab.heroai.contract.common.identity.HeroRef
import io.github.hvtklab.heroai.contract.common.time.GameDate
import kotlinx.serialization.Serializable

@Serializable
data class SessionSyncRequest(
    val schemaVersion: Int = 1,
    val campaign: CampaignIdentity,
    val currentDate: GameDate,
    val playerHero: HeroRef,
)

@Serializable
data class SessionSyncResponse(
    val campaignKey: String,
    val rewoundFromDay: Int? = null,
    val serverVersion: String,
)
