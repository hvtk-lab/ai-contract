package io.github.hvtklab.heroai.contract.bridge

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.common.CampaignKey
import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.FactionId
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.HeroId
import io.github.hvtklab.heroai.contract.common.HeroRef
import io.github.hvtklab.heroai.contract.common.ScenarioId
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SessionSyncGoldenFixtureTest {
    private val fixturesV1Dir: File by lazy {
        val root = System.getProperty("fixturesDir")
            ?: error("fixturesDir system property is not set")
        File(root, "v1")
    }

    private val updateFixtures: Boolean
        get() = System.getProperty("updateFixtures") == "true"

    @Test
    fun sessionSyncRequestMatchesGoldenFixture() {
        val sample = SessionSyncRequest(
            schemaVersion = 1,
            campaign = CampaignRef(
                playerId = HeroId("hero_caocao"),
                scenarioId = ScenarioId("scenario_190"),
                playerName = "Cao Cao",
                birthYear = 155,
            ),
            currentDate = GameDate(year = 190, month = 3, day = 15),
            playerHero = HeroRef(
                heroId = HeroId("hero_caocao"),
                name = "Cao Cao",
                factionId = FactionId("faction_wei"),
            ),
        )

        assertGoldenFixture(
            fileName = "session-sync-request.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<SessionSyncRequest>(it) },
        )
    }

    @Test
    fun sessionSyncResponseMatchesGoldenFixture() {
        val sample = SessionSyncResponse(
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            rewoundFromDay = 68580,
            serverVersion = "0.1.0",
        )

        assertGoldenFixture(
            fileName = "session-sync-response.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<SessionSyncResponse>(it) },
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
