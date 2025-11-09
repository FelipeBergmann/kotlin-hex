package br.com.supervisor.adapters.driven

import br.com.supervisor.domain.entities.Transaction
import br.com.supervisor.domain.ports.TransactionPort
import br.com.supervisor.domain.valueobjects.DateRange
import br.com.supervisor.domain.valueobjects.TransactionId
import br.com.supervisor.domain.valueobjects.YearMonth
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap

@Repository
class TransactionRepositoryAdapter : TransactionPort {
    
    private val storage = ConcurrentHashMap<TransactionId, Transaction>()
    
    override fun save(transaction: Transaction): Transaction {
        storage[transaction.id] = transaction
        return transaction
    }
    
    override fun findAll(): List<Transaction> {
        return storage.values.toList()
    }
    
    override fun findById(id: TransactionId): Transaction? {
        return storage[id]
    }
    
    override fun findByPeriod(period: DateRange): List<Transaction> {
        return storage.values.filter { transaction ->
            val transactionStart = transaction.period.start
            val transactionEnd = transaction.period.end
            
            // Verifica se há interseção entre os períodos
            (transactionStart <= period.end && transactionEnd >= period.start)
        }
    }
    
    override fun findByMonth(yearMonth: YearMonth): List<Transaction> {
        val monthStart = yearMonth.atDay(1)
        val monthEnd = yearMonth.atEndOfMonth()
        
        return storage.values.filter { transaction ->
            val transactionStart = transaction.period.start
            val transactionEnd = transaction.period.end
            
            // Verifica se a transação tem interseção com o mês
            (transactionStart <= monthEnd && transactionEnd >= monthStart)
        }
    }
}

