package br.com.supervisor.domain.valueobjects

import java.time.LocalDate

data class DateRange private constructor(
    val start: LocalDate,
    val end: LocalDate
) {
    companion object {
        fun of(start: LocalDate, end: LocalDate): DateRange {
            require(start <= end) {
                "Start date must be less than or equal to end date. Start: $start, End: $end"
            }
            return DateRange(start, end)
        }
    }
    
    fun contains(date: LocalDate): Boolean {
        return date >= start && date <= end
    }
    
    fun days(): Long {
        return java.time.temporal.ChronoUnit.DAYS.between(start, end) + 1
    }
    
    override fun toString(): String = "$start to $end"
}

