package io.github.hvtklab.heroai.contract.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocalizedText(
    val templateKey: String,
    val params: Map<String, LocalizedParam> = emptyMap(),
    val fallbackText: String? = null,
) {
    init {
        require(templateKey.isNotBlank()) { "templateKey must not be blank" }
    }
}

@Serializable
sealed interface LocalizedParam

@Serializable
@SerialName("text")
data class TextParam(
    val value: String,
) : LocalizedParam

@Serializable
@SerialName("hero")
data class HeroParam(
    val heroId: HeroId,
    val fallbackName: String,
) : LocalizedParam

@Serializable
@SerialName("city")
data class CityParam(
    val cityId: CityId,
    val fallbackName: String,
) : LocalizedParam

@Serializable
@SerialName("faction")
data class FactionParam(
    val factionId: FactionId,
    val fallbackName: String,
) : LocalizedParam
