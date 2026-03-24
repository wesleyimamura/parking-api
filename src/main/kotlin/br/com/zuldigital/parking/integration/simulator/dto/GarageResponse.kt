package br.com.zuldigital.parking.integration.simulator.dto

data class GarageResponse(
    val garage: List<GarageDto>,
    val spots: List<SpotDto>
)