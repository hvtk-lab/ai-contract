package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.Serializable

@Serializable
data class BridgeCommandAckRequest(
    val schemaVersion: Int = 1,
    val campaignKey: CampaignKey,
    val commandIds: List<CommandId>,
    val sessionEpoch: Long? = null,
    val appliedGameDay: Int? = null,
)
