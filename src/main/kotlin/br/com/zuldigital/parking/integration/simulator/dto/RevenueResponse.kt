package br.com.zuldigital.parking.integration.simulator.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal
import java.time.Instant

data class RevenueResponse(

    @JsonProperty("amount")
    val amount: BigDecimal,

    @JsonProperty("currency")
    val currency: String = "BRL",

    @JsonProperty("timestamp")
    val timestamp: Instant? = null,

)