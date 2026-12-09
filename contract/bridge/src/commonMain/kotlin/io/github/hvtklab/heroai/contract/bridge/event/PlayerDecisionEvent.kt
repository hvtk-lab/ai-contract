package io.github.hvtklab.heroai.contract.bridge.event

import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("player_decision")
data class PlayerDecisionEvent(
    val commandId: CommandId,
    val choiceIndex: Int,
) : BridgeEvent
