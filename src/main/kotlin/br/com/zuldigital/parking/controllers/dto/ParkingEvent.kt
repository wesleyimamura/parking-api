package br.com.zuldigital.parking.controllers.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

@JsonInclude(JsonInclude.Include.NON_NULL)
data class ParkingEvent(

    @JsonProperty("license_plate")
    val licensePlate: String,

    @JsonProperty("event_type")
    val eventType: EventType,

    @JsonProperty("entry_time")
    val entryTime: Instant? = null,

    @JsonProperty("exit_time")
    val exitTime: Instant? = null,

    @JsonProperty("lat")
    val lat: Double? = null,

    @JsonProperty("lng")
    val lng: Double? = null
)

enum class EventType {
    ENTRY,
    PARKED,
    EXIT
}