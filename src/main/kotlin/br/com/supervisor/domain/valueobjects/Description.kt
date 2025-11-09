package br.com.supervisor.domain.valueobjects

import kotlin.jvm.JvmInline

@JvmInline
value class Description private constructor(val value: String) {
    companion object {
        private const val MIN_LENGTH = 3
        
        fun of(value: String): Description {
            require(value.isNotBlank()) {
                "Description cannot be blank"
            }
            require(value.trim().length >= MIN_LENGTH) {
                "Description must have at least $MIN_LENGTH characters. Provided: ${value.trim().length}"
            }
            return Description(value.trim())
        }
    }
    
    override fun toString(): String = value
}

