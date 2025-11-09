package br.com.supervisor.domain.valueobjects

import java.math.BigDecimal
import java.math.RoundingMode

data class Money private constructor(
    val amount: BigDecimal
) {
    companion object {
        private const val SCALE = 2
        
        fun of(amount: BigDecimal): Money {
            require(amount >= BigDecimal.ZERO) {
                "Money amount cannot be negative: $amount"
            }
            return Money(amount.setScale(SCALE, RoundingMode.HALF_UP))
        }
        
        fun zero(): Money = Money(BigDecimal.ZERO.setScale(SCALE, RoundingMode.HALF_UP))
    }
    
    fun add(other: Money): Money {
        return Money((this.amount + other.amount).setScale(SCALE, RoundingMode.HALF_UP))
    }
    
    fun subtract(other: Money): Money {
        val result = this.amount - other.amount
        require(result >= BigDecimal.ZERO) {
            "Subtraction result cannot be negative: ${this.amount} - ${other.amount} = $result"
        }
        return Money(result.setScale(SCALE, RoundingMode.HALF_UP))
    }
    
    fun isZero(): Boolean = amount == BigDecimal.ZERO
    
    override fun toString(): String = amount.toString()
}

