package br.com.supervisor.adapters.driver.controller

import br.com.supervisor.domain.entities.Transaction
import br.com.supervisor.domain.ports.TransactionPort
import br.com.supervisor.domain.valueobjects.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

class TransactionController(
    private val transactionPort: TransactionPort
) {
    
    fun createTransaction(
        description: String,
        amount: BigDecimal,
        type: String,
        startDate: LocalDate,
        endDate: LocalDate
    ): Transaction {
        val transaction = Transaction(
            id = TransactionId.generate(),
            description = Description.of(description),
            amount = Money.of(amount),
            type = TransactionType.valueOf(type.uppercase()),
            period = DateRange.of(startDate, endDate),
            createdAt = LocalDateTime.now()
        )
        
        return transactionPort.save(transaction)
    }
    
    fun listTransactions(): List<Transaction> {
        return transactionPort.findAll()
    }
}

