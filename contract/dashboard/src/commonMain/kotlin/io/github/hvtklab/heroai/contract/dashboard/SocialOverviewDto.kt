package io.github.hvtklab.heroai.contract.dashboard

import kotlinx.serialization.Serializable

@Serializable
data class SocialOverviewDto(
    val status: ServerStatusDto,
    val relationships: List<SocialRelationshipDto> = emptyList(),
    val recentEvents: List<SocialEventDto> = emptyList(),
)
