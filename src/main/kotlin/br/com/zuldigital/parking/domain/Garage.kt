package br.com.zuldigital.parking.domain

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "garage")
data class Garage(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,

    @Column(nullable = false, unique = true, length = 10)
    val sector: String,

    @Column(name = "base_price", nullable = false, precision = 10, scale = 2)
    val basePrice: BigDecimal,

    @Column(name = "max_capacity", nullable = false)
    val maxCapacity: Int,

    @Column(name = "created_at", updatable = false, insertable = false)
    val createdAt: Instant? = null,
)
