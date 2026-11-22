package com.usctest.app.ui.common

import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn
import kotlinx.datetime.toLocalDateTime

fun today(): LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault())

/** Time-of-day greeting for the Home header: morning (5–12), afternoon (12–17),
 * evening (17–24), and a neutral late-night fallback (0–5) that avoids implying
 * the user should be asleep. */
fun timeOfDayGreeting(): String {
    val hour = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).hour
    return when (hour) {
        in 5..11 -> "Good morning"
        in 12..16 -> "Good afternoon"
        in 17..23 -> "Good evening"
        else -> "Welcome back"
    }
}

fun LocalDate.plusDays(days: Int): LocalDate = this.plus(days, DateTimeUnit.DAY)

/** Material3 DatePicker works in UTC epoch millis. */
fun LocalDate.toEpochMillisUtc(): Long = this.atStartOfDayIn(TimeZone.UTC).toEpochMilliseconds()

fun Long.toLocalDateUtc(): LocalDate =
    Instant.fromEpochMilliseconds(this).toLocalDateTime(TimeZone.UTC).date

/** e.g. "10/14/2025". */
fun LocalDate.toDisplayString(): String =
    "${monthNumber.toString().padStart(2, '0')}/${dayOfMonth.toString().padStart(2, '0')}/$year"

/**
 * Parses an ISO-8601 instant/date string (e.g. "2026-09-19T00:00:00Z" or "2026-09-19")
 * into MM/DD/YYYY for display. Falls back to the raw string if it isn't parseable,
 * since this value comes from a remotely-updatable JSON file with no format guarantee.
 */
fun String.toDisplayDateOrRaw(): String =
    runCatching {
        Instant.parse(this).toLocalDateTime(TimeZone.UTC).date.toDisplayString()
    }.getOrElse {
        runCatching { LocalDate.parse(this.take(10)).toDisplayString() }.getOrDefault(this)
    }
