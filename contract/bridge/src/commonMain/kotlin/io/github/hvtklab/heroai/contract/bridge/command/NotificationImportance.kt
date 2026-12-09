package io.github.hvtklab.heroai.contract.bridge.command

import kotlinx.serialization.Serializable

@Serializable
enum class NotificationImportance {
    MIN,
    LOW,
    DEFAULT,
    HIGH,
}
