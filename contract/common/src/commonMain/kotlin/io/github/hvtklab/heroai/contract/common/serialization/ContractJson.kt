package io.github.hvtklab.heroai.contract.common.serialization

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json

@OptIn(ExperimentalSerializationApi::class)
val ContractJson: Json = Json {
    ignoreUnknownKeys = true
    encodeDefaults = true
    explicitNulls = false
}

val ContractJsonPretty: Json = Json(ContractJson) {
    prettyPrint = true
}
