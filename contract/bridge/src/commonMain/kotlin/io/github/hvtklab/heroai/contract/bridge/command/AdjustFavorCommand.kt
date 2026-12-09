package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("adjust_favor")
data class AdjustFavorCommand(
    override val commandId: CommandId,
    val heroId: HeroId,
    val favorDelta: Int,
    val agreeDelta: Int = 0,
) : BridgeCommand
