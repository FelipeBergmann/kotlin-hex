package br.com.supervisor.domain.ports

import br.com.supervisor.domain.entities.Transaction
import br.com.supervisor.domain.valueobjects.DateRange
import br.com.supervisor.domain.valueobjects.TransactionId
import br.com.supervisor.domain.valueobjects.YearMonth

interface TransactionPort {
    fun save(transaction: Transaction): Transaction
    fun findAll(): List<Transaction>
    fun findById(id: TransactionId): Transaction?
    fun findByPeriod(period: DateRange): List<Transaction>
    fun findByMonth(yearMonth: YearMonth): List<Transaction>
}

