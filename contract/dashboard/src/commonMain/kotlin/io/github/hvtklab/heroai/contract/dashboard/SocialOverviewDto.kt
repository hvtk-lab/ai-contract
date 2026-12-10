package io.github.hvtklab.heroai.contract.dashboard

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.HeroRef
import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.RelationMetrics
import kotlinx.serialization.Serializable

@Serializable
data class SocialOverviewDto(
    val status: ServerStatusDto,
    val relationships: List<SocialRelationshipDto> = emptyList(),
    val recentEvents: List<SocialEventDto> = emptyList(),
)

@Serializable
data class SocialRelationshipDto(
    val heroA: HeroRef,
    val heroB: HeroRef,
    val relationType: HeroRelationType,
    val metrics: RelationMetrics,
)

@Serializable
data class SocialEventDto(
    val id: Long,
    val date: GameDate,
    val category: String,
    val description: String,
)
