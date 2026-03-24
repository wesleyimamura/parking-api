package br.com.zuldigital.parking.integration.simulator.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal
import java.time.LocalTime

data class GarageDto(
    val sector: String,

    @JsonProperty("base_price")
    val basePrice: BigDecimal,

    @JsonProperty("max_capacity")
    val maxCapacity: Int,

    @JsonProperty("open_hour")
    val openHour: LocalTime,

    @JsonProperty("close_hour")
    val closeHour: LocalTime,

    @JsonProperty("duration_limit_minutes")
    val durationLimitMinutes: Int
)

