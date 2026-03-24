package br.com.zuldigital.parking.domain

import jakarta.persistence.*
import java.time.Instant
import java.time.LocalDateTime

@Entity
@Table(name = "spot")
data class Spot(

    @Id
    val id: Int,

    @Column(nullable = false, length = 10)
    val sector: String,

    val lat: Double,

    val lng: Double,

    @Column(nullable = false)
    var occupied: Boolean,

    @Column(name = "created_at", updatable = false, insertable = false)
    val createdAt: Instant? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "sector",
        referencedColumnName = "sector",
        insertable = false,
        updatable = false
    )
    val garage: Garage? = null
)
