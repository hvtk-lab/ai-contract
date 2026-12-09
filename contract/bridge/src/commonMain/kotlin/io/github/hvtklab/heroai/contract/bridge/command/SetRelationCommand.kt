package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("set_relation")
data class SetRelationCommand(
    override val commandId: CommandId,
    val heroA: HeroId,
    val heroB: HeroId,
    val relationType: HeroRelationType,
) : BridgeCommand
