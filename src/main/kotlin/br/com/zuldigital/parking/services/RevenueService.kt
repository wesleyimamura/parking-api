package br.com.zuldigital.parking.services

import br.com.zuldigital.parking.repository.ParkingRepository
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.temporal.ChronoUnit

@Service
class RevenueService(private val parkingRepository: ParkingRepository
) {
    fun getTotalChargeByPeriodAndSector(date: LocalDate, sector: String): BigDecimal {

        val start = date.atStartOfDay(ZoneOffset.UTC).toInstant()
        val end = start.plus(1, ChronoUnit.DAYS)

        val total = parkingRepository.getTotalChargeByPeriodAndSector(
            start,
            end,
            sector
        )

        return total
    }
}