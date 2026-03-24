package br.com.zuldigital.parking.controllers

import br.com.zuldigital.parking.integration.simulator.dto.GarageResponse
import br.com.zuldigital.parking.services.GarageService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class AdminController(private val garageService: GarageService) {

    @GetMapping("/deleteData")
    fun deleteData() {
        garageService.deleteData()
    }

    @GetMapping("/loadData")
    fun loadData(): GarageResponse {
        return garageService.loadData()
    }
}