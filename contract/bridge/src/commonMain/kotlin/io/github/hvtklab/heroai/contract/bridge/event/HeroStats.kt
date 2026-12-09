package io.github.hvtklab.heroai.contract.bridge.event

import kotlinx.serialization.Serializable

@Serializable
data class HeroStats(
    val rule: Int = 50,
    val force: Int = 50,
    val wise: Int = 50,
    val politics: Int = 50,
    val charm: Int = 50,
    val will: Int = 50,
) {
    init {
        require(force >= 0 && rule >= 0 && will >= 0 && politics >= 0 && charm >= 0 && wise >= 0) {
            "Hero stats must be non-negative"
        }
    }
}
