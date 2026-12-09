package io.github.hvtklab.heroai.contract.common

import kotlinx.serialization.Serializable

@Serializable
data class HeroRef(
    val heroId: HeroId,
    val name: String,
    val factionId: FactionId? = null,
)
