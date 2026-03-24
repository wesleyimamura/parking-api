package br.com.zuldigital.parking.repository

import br.com.zuldigital.parking.domain.Parking
import br.com.zuldigital.parking.domain.ParkingStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDateTime

interface ParkingRepository : JpaRepository<Parking, Long> {

    fun findByLicensePlateAndStatus(
        licensePlate: String,
        status: ParkingStatus
    ): Parking?

    fun findByLicensePlateAndStatusIn(
        licensePlate: String,
        status: Set<ParkingStatus>
    ): List<Parking>

    @Query("""
    SELECT COALESCE(SUM(p.chargeAmount), 0)
    FROM Parking p
    JOIN Spot s ON s.id = p.spotId
    WHERE p.exitTime BETWEEN :start AND :end
      AND s.sector = :sector
""")
    fun getTotalChargeByPeriodAndSector(
        start: Instant,
        end: Instant,
        sector: String
    ): BigDecimal

    fun findByStatus(status: ParkingStatus): List<Parking>

    fun findBySpotId(spotId: Int): List<Parking>

    fun findByEntryTimeBetween(start: LocalDateTime, end: LocalDateTime): List<Parking>

    fun findByExitTimeIsNull(): List<Parking>

    fun countBySpotIdAndExitTimeIsNull(spotId: Int): Long
}
