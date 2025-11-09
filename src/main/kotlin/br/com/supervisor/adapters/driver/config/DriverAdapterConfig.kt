package br.com.supervisor.adapters.driver.config

import br.com.supervisor.adapters.driver.controller.TransactionController
import br.com.supervisor.domain.ports.TransactionPort
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class DriverAdapterConfig {
    
    @Bean
    fun transactionController(transactionPort: TransactionPort): TransactionController {
        return TransactionController(transactionPort)
    }
}

