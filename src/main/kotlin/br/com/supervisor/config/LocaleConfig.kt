package br.com.supervisor.config

import jakarta.annotation.PostConstruct
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.LocaleResolver
import org.springframework.web.servlet.i18n.FixedLocaleResolver
import java.util.*

@Configuration
class LocaleConfig {
    
    @PostConstruct
    fun setDefaultLocale() {
        Locale.setDefault(Locale.US)
    }
    
    @Bean
    fun localeResolver(): LocaleResolver {
        return FixedLocaleResolver(Locale.US)
    }
}

