package io.github.hvtklab.heroai.contract.dashboard.status

import io.github.hvtklab.heroai.contract.common.serialization.ContractJson
import io.github.hvtklab.heroai.contract.common.time.GameDate
import kotlin.test.Test
import kotlin.test.assertEquals

class ServerStatusDtoTest {
    @Test
    fun roundTripsThroughContractJson() {
        val status = ServerStatusDto(
            online = true,
            activeCampaignKey = "a1b2c3d4",
            lastGameDate = GameDate(year = 190, month = 3, day = 15),
            memoryCount = 42,
        )

        val encoded = ContractJson.encodeToString(status)
        val decoded = ContractJson.decodeFromString<ServerStatusDto>(encoded)
        assertEquals(status, decoded)
    }
}
