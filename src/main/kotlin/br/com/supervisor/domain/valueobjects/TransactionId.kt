package br.com.supervisor.domain.valueobjects

import java.util.UUID
import kotlin.jvm.JvmInline

@JvmInline
value class TransactionId(val value: UUID) {
    companion object {
        fun generate(): TransactionId = TransactionId(UUID.randomUUID())
        
        fun from(value: String): TransactionId {
            return TransactionId(UUID.fromString(value))
        }
    }
    
    override fun toString(): String = value.toString()
}

