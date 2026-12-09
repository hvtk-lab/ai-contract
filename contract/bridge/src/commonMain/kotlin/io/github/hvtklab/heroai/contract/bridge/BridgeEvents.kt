package io.github.hvtklab.heroai.contract.bridge

import io.github.hvtklab.heroai.contract.common.CampaignKey
import io.github.hvtklab.heroai.contract.common.CityId
import io.github.hvtklab.heroai.contract.common.CommandId
import io.github.hvtklab.heroai.contract.common.FactionId
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.HeroId
import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.ProvinceId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EventBatchRequest(
    val schemaVersion: Int = 1,
    val campaignKey: CampaignKey,
    val events: List<GameEvent>,
)

@Serializable
data class HeroSnapshot(
    val heroId: HeroId,
    val name: String,
    val factionId: FactionId? = null,
    val cityId: CityId? = null,
    val provinceId: ProvinceId? = null,
    val nativePlayerFavor: Int = 0,
    val playerRelation: HeroRelationType = HeroRelationType.STRANGER,
    val isPlayerFamily: Boolean = false,
    val traits: List<String> = emptyList(),
)

@Serializable
sealed interface GameEvent

@Serializable
@SerialName("day_tick")
data class DayTickEvent(
    val date: GameDate,
    val heroes: List<HeroSnapshot>,
) : GameEvent

@Serializable
@SerialName("battle_ended")
data class BattleEndedEvent(
    val date: GameDate,
    val cityId: CityId? = null,
    val cityName: String,
    val won: Boolean,
    val comradeIds: List<HeroId>,
) : GameEvent

@Serializable
@SerialName("player_decision")
data class PlayerDecisionEvent(
    val commandId: CommandId,
    val choiceIndex: Int,
) : GameEvent
