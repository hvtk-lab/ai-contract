package io.github.hvtklab.heroai.contract.bridge.session

import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import kotlinx.serialization.Serializable

@Serializable
data class SessionSyncResponse(
    val campaignKey: CampaignKey,
    val rewoundFromDay: Int? = null,
    val serverVersion: String,
    val sessionEpoch: Long? = null,
)
