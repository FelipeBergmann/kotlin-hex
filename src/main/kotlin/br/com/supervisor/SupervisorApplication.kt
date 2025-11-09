package br.com.supervisor

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SupervisorApplication

fun main(args: Array<String>) {
    runApplication<SupervisorApplication>(*args)
}

