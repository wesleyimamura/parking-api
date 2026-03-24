package br.com.zuldigital.parking.services

import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.math.RoundingMode

@Service
class PriceService(
) {
    fun getPriceRate(occupancyRate: Double): Double =
        when {
            occupancyRate < 25 -> 0.9 // 10% de desconto
            occupancyRate <= 50 -> 1.0 // sem desconto
            occupancyRate <= 75 -> 1.1 // acrescimo de 10%
            occupancyRate <= 100 -> 1.25 // acrescimo de 25%
            else -> throw IllegalArgumentException("Invalid occupancy rate: $occupancyRate")
        }

    fun getChargeAmount(minutes: Long, basePrice: BigDecimal, priceRate: Double?): BigDecimal {

        if (minutes <= 30)
            return BigDecimal.ZERO;

        // minutos → horas (arredondando para cima)
        val hours = kotlin.math.ceil(minutes / 60.0).toLong()

        return basePrice
            .multiply(BigDecimal.valueOf(hours))
            .multiply(priceRate?.let { BigDecimal.valueOf(it) })
            .setScale(2, RoundingMode.HALF_UP)
    }
}