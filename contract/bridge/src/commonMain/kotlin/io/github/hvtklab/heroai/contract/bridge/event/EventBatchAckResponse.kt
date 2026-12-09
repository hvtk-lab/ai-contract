package io.github.hvtklab.heroai.contract.bridge.event

import kotlinx.serialization.Serializable

@Serializable
data class EventBatchAckResponse(
    val accepted: Boolean = true,
    val processedEvents: Int,
    val queuedCommands: Int,
)
