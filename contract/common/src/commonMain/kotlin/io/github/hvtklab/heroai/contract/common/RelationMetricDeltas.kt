package io.github.hvtklab.heroai.contract.common

import kotlinx.serialization.Serializable

/**
 * Delta adjustments for the four game-native relation metrics.
 */
@Serializable
data class RelationMetricDeltas(
    val favor: Int = 0,
    val respect: Int = 0,
    val gratitude: Int = 0,
    val approval: Int = 0,
) {
    val total: Int
        get() = favor + respect + gratitude + approval
}
