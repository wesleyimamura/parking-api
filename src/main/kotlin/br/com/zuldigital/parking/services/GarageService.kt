package br.com.zuldigital.parking.services

import br.com.zuldigital.parking.domain.Garage
import br.com.zuldigital.parking.domain.Spot
import br.com.zuldigital.parking.integration.simulator.SimulatorClient
import br.com.zuldigital.parking.integration.simulator.dto.GarageResponse
import br.com.zuldigital.parking.repository.GarageRepository
import br.com.zuldigital.parking.repository.ParkingRepository
import br.com.zuldigital.parking.repository.SpotRepository
import org.springframework.stereotype.Service

@Service
class GarageService(
    private val simulatorClient: SimulatorClient,
    private val garageRepository: GarageRepository,
    private val spotRepository: SpotRepository,
    private val parkingRepository: ParkingRepository,
) {
    fun deleteData() {
        parkingRepository.deleteAll()
        spotRepository.deleteAll()
        garageRepository.deleteAll()
    }

    fun loadData(): GarageResponse {
        val response = simulatorClient.getGarageData();

        response.garage.forEach {
            val garage = Garage(
                sector = it.sector,
                basePrice = it.basePrice,
                maxCapacity = it.maxCapacity
            );
            garageRepository.save(garage);
        }

        response.spots.forEach {
            val spot = Spot(
                id = it.id,
                sector = it.sector,
                lat = it.lat,
                lng = it.lng,
                occupied = it.occupied
            )
            spotRepository.save(spot)
        }
        return response
    }
}