package br.com.zuldigital.parking.integration.simulator


import br.com.zuldigital.parking.integration.simulator.dto.GarageResponse
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping

@FeignClient(
    name = "simulatorClient",
    url = "\${simulator.api.url}"
)
interface SimulatorClient {

    @GetMapping("/garage")
    fun getGarageData(): GarageResponse
}
