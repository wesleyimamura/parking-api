package br.com.zuldigital.parking.domain

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "parking")
data class Parking(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "license_plate", nullable = false, length = 10)
    val licensePlate: String,

    @Column(name = "entry_time", nullable = false)
    val entryTime: Instant,

    @Column(name = "occupancy_rate", nullable = false)
    val occupancyRate: Double?,

    @Column(name = "price_rate", nullable = false)
    val priceRate: Double?,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: ParkingStatus,

    @Column(name = "spot_id", nullable = true)
    var spotId: Int?,

    @Column(nullable = true, length = 10)
    var sector: String?,

    @Column(name = "exit_time", nullable = true)
    var exitTime: Instant? = null,

    @Column(name = "charge_amount", nullable = true, precision = 10, scale = 2)
    var chargeAmount: BigDecimal?,

    @Column(name = "created_at", insertable = false, updatable = false)
    val createdAt: Instant? = null
)

enum class ParkingStatus {
    ENTRY,
    PARKED,
    EXIT
}