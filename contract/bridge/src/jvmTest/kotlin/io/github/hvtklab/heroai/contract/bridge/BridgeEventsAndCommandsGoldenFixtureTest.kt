package io.github.hvtklab.heroai.contract.bridge

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.common.CampaignKey
import io.github.hvtklab.heroai.contract.common.CityId
import io.github.hvtklab.heroai.contract.common.CityParam
import io.github.hvtklab.heroai.contract.common.CommandId
import io.github.hvtklab.heroai.contract.common.FactionId
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.HeroId
import io.github.hvtklab.heroai.contract.common.HeroParam
import io.github.hvtklab.heroai.contract.common.HeroRelationType
import io.github.hvtklab.heroai.contract.common.LocalizedText
import io.github.hvtklab.heroai.contract.common.ProvinceId
import io.github.hvtklab.heroai.contract.common.TextParam
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class BridgeEventsAndCommandsGoldenFixtureTest {
    private val fixturesV1Dir: File by lazy {
        val root = System.getProperty("fixturesDir")
            ?: error("fixturesDir system property is not set")
        File(root, "v1")
    }

    private val updateFixtures: Boolean
        get() = System.getProperty("updateFixtures") == "true"

    @Test
    fun eventBatchRequestMatchesGoldenFixture() {
        val sample = EventBatchRequest(
            schemaVersion = 1,
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            events = listOf(
                DayTickEvent(
                    date = GameDate(year = 190, month = 3, day = 15),
                    heroes = listOf(
                        HeroSnapshot(
                            heroId = HeroId("hero_guanyu"),
                            name = "Guan Yu",
                            factionId = FactionId("faction_shu"),
                            cityId = CityId("city_xiapi"),
                            provinceId = ProvinceId("province_xu"),
                            nativePlayerFavor = 75,
                            playerRelation = HeroRelationType.SWORN_SIBLING,
                            isPlayerFamily = true,
                            traits = listOf("loyal", "brave"),
                        ),
                    ),
                ),
                BattleEndedEvent(
                    date = GameDate(year = 190, month = 3, day = 15),
                    cityId = CityId("city_xiapi"),
                    cityName = "Xiapi",
                    won = true,
                    comradeIds = listOf(HeroId("hero_liubei"), HeroId("hero_guanyu")),
                ),
                PlayerDecisionEvent(
                    commandId = CommandId("cmd_004"),
                    choiceIndex = 0,
                ),
            ),
        )

        assertGoldenFixture(
            fileName = "event-batch-request.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<EventBatchRequest>(it) },
        )
    }

    @Test
    fun commandInboxResponseMatchesGoldenFixture() {
        val sample = CommandInboxResponse(
            schemaVersion = 1,
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            commands = listOf(
                AdjustFavorCommand(
                    commandId = CommandId("cmd_001"),
                    heroId = HeroId("hero_guanyu"),
                    favorDelta = 5,
                    agreeDelta = 2,
                ),
                SetRelationCommand(
                    commandId = CommandId("cmd_002"),
                    heroA = HeroId("hero_liubei"),
                    heroB = HeroId("hero_guanyu"),
                    relationType = HeroRelationType.SWORN_SIBLING,
                ),
                ShowNotificationCommand(
                    commandId = CommandId("cmd_003"),
                    title = LocalizedText(templateKey = "social.sworn_brotherhood.title"),
                    message = LocalizedText(
                        templateKey = "social.sworn_brotherhood.body",
                        params = mapOf(
                            "heroA" to HeroParam(HeroId("hero_liubei"), "Liu Bei"),
                            "heroB" to HeroParam(HeroId("hero_guanyu"), "Guan Yu"),
                            "city" to CityParam(CityId("city_xiapi"), "Xiapi"),
                            "battles" to TextParam("3"),
                        ),
                    ),
                    importance = NotificationImportance.HIGH,
                    subjectHeroId = HeroId("hero_guanyu"),
                ),
                PromptPlayerChoiceCommand(
                    commandId = CommandId("cmd_004"),
                    title = LocalizedText(templateKey = "social.proposal.title"),
                    description = LocalizedText(
                        templateKey = "social.proposal.body",
                        params = mapOf(
                            "hero" to HeroParam(HeroId("hero_diaochan"), "Diao Chan"),
                        ),
                    ),
                    choices = listOf(
                        LocalizedText(templateKey = "common.accept"),
                        LocalizedText(templateKey = "common.decline"),
                    ),
                ),
            ),
        )

        assertGoldenFixture(
            fileName = "command-inbox-response.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<CommandInboxResponse>(it) },
        )
    }

    private fun <T> assertGoldenFixture(
        fileName: String,
        actual: T,
        encode: (T) -> String,
        decode: (String) -> T,
    ) {
        val file = File(fixturesV1Dir, fileName)
        val serialized = encode(actual).replace("\r\n", "\n").trimEnd('\n') + "\n"

        if (updateFixtures) {
            file.parentFile.mkdirs()
            file.writeText(serialized, Charsets.UTF_8)
        }

        assertTrue(file.exists(), "Golden fixture missing: ${file.absolutePath}")
        val expected = file.readText(Charsets.UTF_8).replace("\r\n", "\n")
        assertEquals(expected, serialized, "Golden fixture mismatch for $fileName")
        assertEquals(actual, decode(expected), "Golden fixture round-trip mismatch for $fileName")
    }
}
