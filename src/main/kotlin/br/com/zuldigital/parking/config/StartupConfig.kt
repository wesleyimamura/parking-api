package br.com.zuldigital.parking.config

import br.com.zuldigital.parking.services.GarageService
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class StartupConfig {
    @Bean
    fun runOnStartup(garageService: GarageService): ApplicationRunner {
        return ApplicationRunner { args: ApplicationArguments? ->
            garageService.loadData()
        }
    }
}