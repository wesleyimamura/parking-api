package br.com.zuldigital.parking.controllers

import br.com.zuldigital.parking.controllers.dto.ParkingEvent
import br.com.zuldigital.parking.services.ParkingService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class ParkingController(private val parkingService: ParkingService) {

    @PostMapping("/webhook")
    fun webhook(@RequestBody parkingEvent: ParkingEvent) {
        println(parkingEvent)
        parkingService.processEvent(parkingEvent)
    }

}