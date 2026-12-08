package com.innoji.evinsight2.data.model

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeFormatterBuilder
import java.time.format.DateTimeParseException
import java.time.temporal.ChronoField
import java.util.Locale

object NewsDateFormatter {
    private val zoneId: ZoneId = ZoneId.systemDefault()
    private val indonesiaLocale = Locale("id", "ID")
    private val outputFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", indonesiaLocale)

    private val monthAliases = mapOf(
        "januari" to "January",
        "jan" to "January",
        "februari" to "February",
        "feb" to "February",
        "maret" to "March",
        "mar" to "March",
        "april" to "April",
        "apr" to "April",
        "mei" to "May",
        "may" to "May",
        "juni" to "June",
        "jun" to "June",
        "juli" to "July",
        "jul" to "July",
        "agustus" to "August",
        "agu" to "August",
        "aug" to "August",
        "september" to "September",
        "sep" to "September",
        "oktober" to "October",
        "okt" to "October",
        "oct" to "October",
        "november" to "November",
        "nov" to "November",
        "desember" to "December",
        "des" to "December",
        "dec" to "December"
    )

    private val localDatePatterns = listOf(
        "yyyy-MM-dd",
        "dd-MM-yyyy",
        "dd/MM/yyyy",
        "yyyy/MM/dd",
        "d MMM yyyy",
        "dd MMM yyyy",
        "d MMMM yyyy",
        "dd MMMM yyyy",
        "MMM d, yyyy",
        "MMMM d, yyyy"
    ).map { DateTimeFormatter.ofPattern(it, Locale.ENGLISH) }

    private val localDateTimePatterns = listOf(
        "yyyy-MM-dd HH:mm:ss",
        "yyyy-MM-dd'T'HH:mm:ss",
        "yyyy-MM-dd'T'HH:mm:ss.SSS",
        "dd-MM-yyyy HH:mm:ss",
        "dd/MM/yyyy HH:mm:ss"
    ).map { DateTimeFormatter.ofPattern(it, Locale.ENGLISH) }

    private val flexibleDateTime = DateTimeFormatterBuilder()
        .parseCaseInsensitive()
        .appendPattern("EEE, dd MMM yyyy HH:mm:ss")
        .optionalStart()
        .appendPattern(" Z")
        .optionalEnd()
        .parseDefaulting(ChronoField.HOUR_OF_DAY, 0)
        .parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0)
        .parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0)
        .toFormatter(Locale.ENGLISH)

    fun parseToMillis(rawDate: String): Long {
        val normalized = normalizeDate(rawDate)
        if (normalized.isBlank()) return 0L

        parseOrNull { Instant.parse(normalized).toEpochMilli() }?.let { return it }
        parseOrNull { OffsetDateTime.parse(normalized).toInstant().toEpochMilli() }?.let { return it }
        parseOrNull { ZonedDateTime.parse(normalized, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli() }?.let { return it }
        parseOrNull { ZonedDateTime.parse(normalized, flexibleDateTime).toInstant().toEpochMilli() }?.let { return it }

        localDateTimePatterns.forEach { formatter ->
            parseOrNull {
                LocalDateTime.parse(normalized, formatter)
                    .atZone(zoneId)
                    .toInstant()
                    .toEpochMilli()
            }?.let { return it }
        }

        localDatePatterns.forEach { formatter ->
            parseOrNull {
                LocalDate.parse(normalized, formatter)
                    .atStartOfDay(zoneId)
                    .toInstant()
                    .toEpochMilli()
            }?.let { return it }
        }

        return 0L
    }

    fun formatDateOnly(rawDate: String): String {
        val millis = parseToMillis(rawDate)
        if (millis == 0L) return rawDate

        return Instant.ofEpochMilli(millis)
            .atZone(zoneId)
            .toLocalDate()
            .format(outputFormatter)
    }

    private fun normalizeDate(rawDate: String): String {
        var value = rawDate.trim()
            .replace(",", ", ")
            .replace(Regex("\\s+"), " ")

        monthAliases.forEach { (idMonth, englishMonth) ->
            value = value.replace(Regex("\\b$idMonth\\b", RegexOption.IGNORE_CASE), englishMonth)
        }
        return value
    }

    private inline fun parseOrNull(parser: () -> Long): Long? {
        return try {
            parser()
        } catch (_: DateTimeParseException) {
            null
        } catch (_: IllegalArgumentException) {
            null
        }
    }
}
