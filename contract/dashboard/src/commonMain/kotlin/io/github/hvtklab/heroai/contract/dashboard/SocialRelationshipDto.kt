package io.github.hvtklab.heroai.contract.dashboard

import io.github.hvtklab.heroai.contract.common.HeroRef
import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.RelationMetrics
import kotlinx.serialization.Serializable

@Serializable
data class SocialRelationshipDto(
    val heroA: HeroRef,
    val heroB: HeroRef,
    val relationType: HeroRelationType,
    val metrics: RelationMetrics,
)