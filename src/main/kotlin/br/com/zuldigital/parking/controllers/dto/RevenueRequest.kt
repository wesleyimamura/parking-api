package br.com.zuldigital.parking.controllers.dto

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant
import java.time.LocalDate

@JsonInclude(JsonInclude.Include.NON_NULL)
data class RevenueRequest(

    @JsonFormat(pattern = "yyyy-MM-dd")
    val date: LocalDate,

    val sector: String
)
