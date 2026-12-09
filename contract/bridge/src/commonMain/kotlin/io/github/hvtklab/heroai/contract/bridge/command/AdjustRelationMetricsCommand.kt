package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("adjust_relation_metrics")
data class AdjustRelationMetricsCommand(
    override val commandId: CommandId,
    val heroA: HeroId,
    val heroB: HeroId,
    val favorDelta: Int = 0,
    val respectDelta: Int = 0,
    val gratitudeDelta: Int = 0,
    val approvalDelta: Int = 0,
) : BridgeCommand
