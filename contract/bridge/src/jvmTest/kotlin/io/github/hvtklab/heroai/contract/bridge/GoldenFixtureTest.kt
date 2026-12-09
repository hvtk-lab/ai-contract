package io.github.hvtklab.heroai.contract.bridge

import io.github.hvtklab.heroai.contract.common.CampaignIdentity
import io.github.hvtklab.heroai.contract.common.ContractJsonPretty
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.HeroRef
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GoldenFixtureTest {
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
            campaign = CampaignIdentity(
                playerId = "hero_caocao",
                scenarioId = "scenario_190",
                playerName = "Cao Cao",
                birthYear = 155,
            ),
            currentDate = GameDate(year = 190, month = 3, day = 15),
            playerHero = HeroRef(
                heroId = "hero_caocao",
                name = "Cao Cao",
                factionId = "faction_wei",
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
            campaignKey = "a1b2c3d4e5f60708",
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
