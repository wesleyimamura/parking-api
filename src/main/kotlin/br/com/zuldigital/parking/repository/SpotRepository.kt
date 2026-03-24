package br.com.zuldigital.parking.repository

import br.com.zuldigital.parking.domain.Spot
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.util.Optional

interface SpotRepository : JpaRepository<Spot, Int> {

    fun findByLatAndLng(lat: Double, lng: Double): Spot?

    fun findBySector(sector: String): List<Spot>

    fun countBySectorAndOccupied(sector: String, occupied: Boolean): Long

    @Query("""
    SELECT 
        (SUM(CASE WHEN s.occupied = true THEN 1 ELSE 0 END) * 100.0) / COUNT(s)
    FROM Spot s
""")
    fun getOccupancyRate(): Double
}
