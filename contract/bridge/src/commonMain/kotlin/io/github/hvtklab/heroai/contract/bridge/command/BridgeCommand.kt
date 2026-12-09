package io.github.hvtklab.heroai.contract.bridge.command

import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.Serializable

@Serializable
sealed interface BridgeCommand {
    val commandId: CommandId
}
