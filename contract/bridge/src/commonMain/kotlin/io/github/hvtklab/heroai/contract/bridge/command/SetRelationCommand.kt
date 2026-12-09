package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.HeroPair
import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("set_relation")
data class SetRelationCommand(
    override val commandId: CommandId,
    val pair: HeroPair,
    val relationType: HeroRelationType,
) : BridgeCommand
