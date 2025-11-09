package br.com.supervisor.domain.entities

import br.com.supervisor.domain.valueobjects.*
import java.time.LocalDateTime

data class Transaction(
    val id: TransactionId,
    val description: Description,
    val amount: Money,
    val type: TransactionType,
    val period: DateRange,
    val createdAt: LocalDateTime
) {
    fun isIncome(): Boolean = type == TransactionType.INCOME
    
    fun isExpense(): Boolean = type == TransactionType.EXPENSE
}

