package io.github.hvtklab.heroai.contract.bridge

import io.github.hvtklab.heroai.contract.common.CampaignKey
import io.github.hvtklab.heroai.contract.common.CommandId
import io.github.hvtklab.heroai.contract.common.HeroId
import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.LocalizedText
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class NotificationImportance {
    MIN,
    LOW,
    DEFAULT,
    HIGH,
}

@Serializable
data class CommandInboxResponse(
    val schemaVersion: Int = 1,
    val campaignKey: CampaignKey,
    val commands: List<BridgeCommand>,
)

@Serializable
sealed interface BridgeCommand {
    val commandId: CommandId
}

@Serializable
@SerialName("adjust_favor")
data class AdjustFavorCommand(
    override val commandId: CommandId,
    val heroId: HeroId,
    val favorDelta: Int,
    val agreeDelta: Int = 0,
) : BridgeCommand

@Serializable
@SerialName("set_relation")
data class SetRelationCommand(
    override val commandId: CommandId,
    val heroA: HeroId,
    val heroB: HeroId,
    val relationType: HeroRelationType,
) : BridgeCommand

@Serializable
@SerialName("show_notification")
data class ShowNotificationCommand(
    override val commandId: CommandId,
    val title: LocalizedText,
    val message: LocalizedText,
    val importance: NotificationImportance = NotificationImportance.DEFAULT,
    val subjectHeroId: HeroId? = null,
) : BridgeCommand

@Serializable
@SerialName("prompt_player_choice")
data class PromptPlayerChoiceCommand(
    override val commandId: CommandId,
    val title: LocalizedText,
    val description: LocalizedText,
    val choices: List<LocalizedText>,
) : BridgeCommand {
    init {
        require(choices.isNotEmpty()) { "choices must not be empty" }
    }
}
