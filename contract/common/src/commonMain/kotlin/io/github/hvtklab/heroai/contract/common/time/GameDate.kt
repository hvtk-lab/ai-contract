package io.github.hvtklab.heroai.contract.common.time

import kotlinx.serialization.Serializable

@Serializable
data class GameDate(
    val year: Int,
    val month: Int,
    val day: Int,
) {
    init {
        require(month in 1..12) { "month must be in 1..12, got $month" }
        require(day in 1..30) { "day must be in 1..30, got $day" }
    }

    val gameDay: Int
        get() = year * 360 + month * 30 + day
}
