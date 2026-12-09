package io.github.hvtklab.heroai.contract.bridge.event

import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.RelationMetrics
import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ProvinceId
import kotlinx.serialization.Serializable

@Serializable
data class HeroSnapshot(
    val heroId: HeroId,
    val name: String,
    val factionId: FactionId? = null,
    val cityId: CityId? = null,
    val provinceId: ProvinceId? = null,
    val nativePlayerMetrics: RelationMetrics = RelationMetrics(),
    val playerRelation: HeroRelationType = HeroRelationType.STRANGER,
    val traits: List<String> = emptyList(),
    val stats: HeroStats = HeroStats(),
    val isCivil: Boolean = false,
    val merit: Int = 0,
)
