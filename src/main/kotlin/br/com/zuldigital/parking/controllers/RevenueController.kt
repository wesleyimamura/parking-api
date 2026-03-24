package br.com.zuldigital.parking.controllers


import br.com.zuldigital.parking.controllers.dto.RevenueRequest
import br.com.zuldigital.parking.integration.simulator.dto.RevenueResponse
import br.com.zuldigital.parking.services.RevenueService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.time.ZoneOffset

@RestController
class RevenueController(private val revenueService: RevenueService) {

    @GetMapping("/revenue")
    fun revenue(@RequestBody revenueRequest: RevenueRequest): RevenueResponse {

        return RevenueResponse(
            amount = revenueService.getTotalChargeByPeriodAndSector(revenueRequest.date, revenueRequest.sector),
            timestamp = revenueRequest.date
                .atStartOfDay(ZoneOffset.UTC)
            .toInstant())
    }
}