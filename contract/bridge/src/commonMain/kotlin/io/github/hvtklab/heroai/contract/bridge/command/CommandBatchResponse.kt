package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import kotlinx.serialization.Serializable

@Serializable
data class CommandBatchResponse(
    val schemaVersion: Int = 1,
    val campaignKey: CampaignKey,
    val commands: List<BridgeCommand>,
)
