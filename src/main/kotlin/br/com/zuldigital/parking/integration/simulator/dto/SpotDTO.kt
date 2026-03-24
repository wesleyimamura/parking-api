package br.com.zuldigital.parking.integration.simulator.dto

data class SpotDto(
    val id: Int,
    val sector: String,
    val lat: Double,
    val lng: Double,
    val occupied: Boolean
)
