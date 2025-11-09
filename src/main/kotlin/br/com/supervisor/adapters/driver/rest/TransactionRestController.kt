package br.com.supervisor.adapters.driver.rest

import br.com.supervisor.adapters.driver.controller.TransactionController
import br.com.supervisor.adapters.driver.dto.TransactionRequest
import br.com.supervisor.adapters.driver.dto.TransactionResponse
import br.com.supervisor.adapters.driver.dto.TransactionTypeDto
import br.com.supervisor.domain.entities.Transaction
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/transactions")
@Validated
class TransactionRestController(
    private val transactionController: TransactionController
) {
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createTransaction(@Valid @RequestBody request: TransactionRequest): TransactionResponse {
        val transaction = transactionController.createTransaction(
            description = request.description,
            amount = request.amount,
            type = request.type.name,
            startDate = request.startDate,
            endDate = request.endDate
        )
        
        return toResponse(transaction)
    }
    
    @GetMapping
    fun getAllTransactions(): List<TransactionResponse> {
        return transactionController.listTransactions()
            .map { toResponse(it) }
    }
    
    private fun toResponse(transaction: Transaction): TransactionResponse {
        return TransactionResponse(
            id = transaction.id.value.toString(),
            description = transaction.description.value,
            amount = transaction.amount.amount,
            type = TransactionTypeDto.valueOf(transaction.type.name),
            periodStart = transaction.period.start,
            periodEnd = transaction.period.end,
            createdAt = transaction.createdAt
        )
    }
}

