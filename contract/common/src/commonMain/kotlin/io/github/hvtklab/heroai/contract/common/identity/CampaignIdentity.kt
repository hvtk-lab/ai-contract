package io.github.hvtklab.heroai.contract.common.identity

import kotlinx.serialization.Serializable

@Serializable
data class CampaignIdentity(
    val playerId: String,
    val scenarioId: String,
    val playerName: String,
    val birthYear: Int,
    val branchId: String? = null,
) {
    init {
        require(playerId.isNotBlank()) { "playerId must not be blank" }
        require(scenarioId.isNotBlank()) { "scenarioId must not be blank" }
        require(playerName.isNotBlank()) { "playerName must not be blank" }
    }
}
