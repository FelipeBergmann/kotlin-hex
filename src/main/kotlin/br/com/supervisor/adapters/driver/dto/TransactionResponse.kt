package br.com.supervisor.adapters.driver.dto

import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class TransactionResponse(
    val id: String,
    val description: String,
    val amount: BigDecimal,
    val type: TransactionTypeDto,
    val periodStart: LocalDate,
    val periodEnd: LocalDate,
    val createdAt: LocalDateTime
)

