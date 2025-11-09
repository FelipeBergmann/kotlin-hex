package br.com.supervisor.adapters.driver.dto

import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.time.LocalDate

data class TransactionRequest(
    @field:NotBlank(message = "Description is required")
    @field:Size(min = 3, message = "Description must have at least 3 characters")
    val description: String,
    
    @field:NotNull(message = "Amount is required")
    @field:DecimalMin(value = "0.0", inclusive = true, message = "Amount must be greater than or equal to 0")
    val amount: BigDecimal,
    
    @field:NotNull(message = "Type is required")
    val type: TransactionTypeDto,
    
    @field:NotNull(message = "Start date is required")
    val startDate: LocalDate,
    
    @field:NotNull(message = "End date is required")
    val endDate: LocalDate
)

