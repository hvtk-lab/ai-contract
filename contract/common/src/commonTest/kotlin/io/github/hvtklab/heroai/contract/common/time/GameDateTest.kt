package io.github.hvtklab.heroai.contract.common.time

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class GameDateTest {
    @Test
    fun gameDayIsMonotonicAcrossMonthsAndYears() {
        val endOfMonth = GameDate(year = 190, month = 1, day = 30)
        val nextMonth = GameDate(year = 190, month = 2, day = 1)
        val nextYear = GameDate(year = 191, month = 1, day = 1)

        assertTrue(nextMonth.gameDay > endOfMonth.gameDay)
        assertTrue(nextYear.gameDay > nextMonth.gameDay)
        assertEquals(190 * 360 + 30 + 30, endOfMonth.gameDay)
    }

    @Test
    fun rejectsInvalidMonthOrDay() {
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 0, day = 1) }
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 13, day = 1) }
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 1, day = 0) }
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 1, day = 31) }
    }
}
