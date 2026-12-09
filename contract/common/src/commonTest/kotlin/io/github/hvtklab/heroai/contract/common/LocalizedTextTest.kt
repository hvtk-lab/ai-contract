package io.github.hvtklab.heroai.contract.common

import io.github.hvtklab.heroai.contract.ContractJson
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LocalizedTextTest {
    @Test
    fun roundTripsAllParamTypesWithTypeDiscriminator() {
        val text = LocalizedText(
            templateKey = "social.sworn_brotherhood",
            params = mapOf(
                "heroA" to HeroParam(HeroId("hero_liubei"), "Liu Bei"),
                "city" to CityParam(CityId("city_xiapi"), "Xiapi"),
                "faction" to FactionParam(FactionId("faction_shu"), "Shu"),
                "count" to TextParam("3"),
            ),
            fallbackText = "Liu Bei forged a bond in Xiapi.",
        )

        val encoded = ContractJson.encodeToString(text)
        assertTrue(encoded.contains("\"type\":\"hero\""))
        assertTrue(encoded.contains("\"type\":\"city\""))
        assertTrue(encoded.contains("\"type\":\"faction\""))
        assertTrue(encoded.contains("\"type\":\"text\""))

        val decoded = ContractJson.decodeFromString<LocalizedText>(encoded)
        assertEquals(text, decoded)
    }
}
