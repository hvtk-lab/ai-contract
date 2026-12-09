package io.github.hvtklab.heroai.contract.common

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class HeroId(val value: String) {
    init {
        require(value.isNotBlank()) { "HeroId must not be blank" }
    }
}

@Serializable
@JvmInline
value class FactionId(val value: String) {
    init {
        require(value.isNotBlank()) { "FactionId must not be blank" }
    }
}

@Serializable
@JvmInline
value class ScenarioId(val value: String) {
    init {
        require(value.isNotBlank()) { "ScenarioId must not be blank" }
    }
}

@Serializable
@JvmInline
value class CampaignKey(val value: String) {
    init {
        require(value.isNotBlank()) { "CampaignKey must not be blank" }
    }
}
