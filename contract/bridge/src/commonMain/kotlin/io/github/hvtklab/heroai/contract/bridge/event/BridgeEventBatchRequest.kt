package io.github.hvtklab.heroai.contract.bridge.event

import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import kotlinx.serialization.Serializable

@Serializable
data class BridgeEventBatchRequest(
    val schemaVersion: Int = 1,
    val campaignKey: CampaignKey,
    val events: List<BridgeEvent>,
    val sessionEpoch: Long? = null,
    val batchSequence: Long? = null,
)
