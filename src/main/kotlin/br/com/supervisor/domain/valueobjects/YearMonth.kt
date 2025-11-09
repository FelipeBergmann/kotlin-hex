package br.com.supervisor.domain.valueobjects

import java.time.YearMonth as JavaYearMonth
import kotlin.jvm.JvmInline

@JvmInline
value class YearMonth(val value: JavaYearMonth) {
    companion object {
        fun of(year: Int, month: Int): YearMonth {
            require(month in 1..12) { "Month must be between 1 and 12" }
            require(year >= 1900) { "Year must be >= 1900" }
            return YearMonth(JavaYearMonth.of(year, month))
        }
        
        fun from(yearMonth: JavaYearMonth): YearMonth {
            return YearMonth(yearMonth)
        }
        
        fun now(): YearMonth {
            return YearMonth(JavaYearMonth.now())
        }
        
        fun parse(text: String): YearMonth {
            return YearMonth(JavaYearMonth.parse(text))
        }
    }
    
    fun atDay(dayOfMonth: Int): java.time.LocalDate {
        return value.atDay(dayOfMonth)
    }
    
    fun atEndOfMonth(): java.time.LocalDate {
        return value.atEndOfMonth()
    }
    
    fun lengthOfMonth(): Int {
        return value.lengthOfMonth()
    }
    
    fun year(): Int {
        return value.year
    }
    
    fun monthValue(): Int {
        return value.monthValue
    }
    
    override fun toString(): String = value.toString()
}

