package io.github.hvtklab.heroai.contract.common.identity

import kotlinx.serialization.Serializable

@Serializable
data class HeroRef(
    val heroId: String,
    val name: String,
    val factionId: String? = null,
)
