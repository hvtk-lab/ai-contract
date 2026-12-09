package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.HeroPair
import io.github.hvtklab.heroai.contract.common.RelationMetricDeltas
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("adjust_relation_metrics")
data class AdjustRelationMetricsCommand(
    override val commandId: CommandId,
    val pair: HeroPair,
    val deltas: RelationMetricDeltas = RelationMetricDeltas(),
) : ServerCommand
