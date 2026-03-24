package br.com.zuldigital.parking.repository

import br.com.zuldigital.parking.domain.Garage
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface GarageRepository : JpaRepository<Garage, Int> {

    fun findBySector(sector: String): Optional<Garage>

    fun existsBySector(sector: String): Boolean
}
