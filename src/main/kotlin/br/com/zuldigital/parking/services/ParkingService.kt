package br.com.zuldigital.parking.services

import br.com.zuldigital.parking.controllers.dto.EventType
import br.com.zuldigital.parking.controllers.dto.ParkingEvent
import br.com.zuldigital.parking.domain.Parking
import br.com.zuldigital.parking.domain.ParkingStatus
import br.com.zuldigital.parking.exception.business.InvalidRequestException
import br.com.zuldigital.parking.exception.business.ParkedWithoutSpotIdException
import br.com.zuldigital.parking.exception.business.ParkingAlreadyEnteredException
import br.com.zuldigital.parking.exception.business.ParkingFullException
import br.com.zuldigital.parking.exception.business.ParkingNotFoundException
import br.com.zuldigital.parking.exception.business.PriceException
import br.com.zuldigital.parking.exception.business.SpotAlreadyParkedException
import br.com.zuldigital.parking.exception.business.SpotNotFoundException
import br.com.zuldigital.parking.repository.GarageRepository
import br.com.zuldigital.parking.repository.ParkingRepository
import br.com.zuldigital.parking.repository.SpotRepository
import org.springframework.stereotype.Service
import java.time.Duration

@Service
class ParkingService(
    private val parkingRepository: ParkingRepository,
    private val spotRepository: SpotRepository,
    private val priceService: PriceService,
    private val garageRepository: GarageRepository
) {

    fun processEvent(parkingEvent: ParkingEvent) {

        when(parkingEvent.eventType) {
            EventType.ENTRY -> processEntry(parkingEvent)
            EventType.PARKED -> processParked(parkingEvent)
            EventType.EXIT -> processExit(parkingEvent)
        }
    }

    private fun processEntry(parkingEvent: ParkingEvent) {

        // Verificar taxa de ocupacao
        val occupancyRate = spotRepository.getOccupancyRate()

        // se tiver vaga disponivel permitir entrar
        if (occupancyRate < 100) {

            // verificacao para nao permitir segundo evento de entrada para o mesmo veiculo com estacionamento em aberto
            val alreadyEnteredList: List<Parking> = parkingRepository.findByLicensePlateAndStatusIn(
                parkingEvent.licensePlate, status =
                    setOf<ParkingStatus>(ParkingStatus.ENTRY, ParkingStatus.PARKED))
            if (alreadyEnteredList.isNotEmpty()) {
                throw ParkingAlreadyEnteredException("Veiculo com esta placa ja entrou ou consta como estacionado")
            }

            // obter taxa de preco
            val priceRate = priceService.getPriceRate(occupancyRate)

            // registrar entrada
            val parking: Parking = Parking(
                licensePlate = parkingEvent.licensePlate,
                entryTime = parkingEvent.entryTime ?: throw ParkingAlreadyEnteredException("Veiculo com esta placa ja entrou ou consta como estacionado"),
                occupancyRate = occupancyRate,
                priceRate = priceRate,
                status = ParkingStatus.valueOf(parkingEvent.eventType.toString()),
                chargeAmount = null,
                spotId = null,
                sector = null)
            parkingRepository.save(parking)
        }
        // se nao tiver vaga disponivel nao deixar entrar
        else {
            throw ParkingFullException("Sem vagas disponiveis")
        }
    }

    private fun processParked(parkingEvent: ParkingEvent) {

        if (parkingEvent.lat == null || parkingEvent.lng == null)
            throw InvalidRequestException("Data e Hora da entrada e coordenadas de latitude e longitude sao obrigatorias para evento de entrada")

        val spot = spotRepository.findByLatAndLng(parkingEvent.lat, parkingEvent.lng)

        spot?.let {
            println(spot)

            if (spot.occupied)
                throw SpotAlreadyParkedException("Vaga ja ocupada")

            val parking = parkingRepository.findByLicensePlateAndStatus(
                parkingEvent.licensePlate, ParkingStatus.ENTRY)

            parking?.let {
                spot.occupied = true;
                parking.spotId = spot.id
                parking.sector = spot.sector
                parking.status = ParkingStatus.PARKED

                spotRepository.save(spot)
                parkingRepository.save(parking)

            } ?: run {
                throw ParkingNotFoundException("Registro de entrada do veiculo com placa ${parkingEvent.licensePlate} nao encontrado")
            }
        } ?: run {
            throw SpotNotFoundException("Nao foi possivel encontrar a vaga baseado nas coordenadas")
        }
    }

    private fun processExit(parkingEvent: ParkingEvent) {

        if (parkingEvent.exitTime == null)
            throw InvalidRequestException("Data e Hora de saida obrigatoria para evento de saida")

        val parking = parkingRepository.findByLicensePlateAndStatus(
            parkingEvent.licensePlate, ParkingStatus.PARKED)

        parking?.let {

            parking.spotId?.let { id ->

                val spot = spotRepository.findById(id).orElse(null)
                spot?.let {

                    val minutes = Duration.between(parking.entryTime, parkingEvent.exitTime).toMinutes()

                    val garage = garageRepository.findBySector(spot.sector).orElse(null)

                    if (parking.occupancyRate == null)
                        throw PriceException("Nao e possivel calcular preco com taxa de ocupacao vazia ${parking.id} ")

                    val chargeAmount = priceService.getChargeAmount(minutes, garage.basePrice, parking.priceRate)

                    spot.occupied = false
                    parking.exitTime = parkingEvent.exitTime
                    parking.chargeAmount = chargeAmount
                    parking.status = ParkingStatus.EXIT

                    spotRepository.save(spot)
                    parkingRepository.save(parking)
                } ?: run {
                    throw SpotNotFoundException("Nao foi possivel encontrar a vaga com id ${parking.spotId}")
                }
            } ?: run {
                throw ParkedWithoutSpotIdException("Registro de veiculo estacionado com placa ${parkingEvent.licensePlate} sem vaga identificada")
            }
        } ?: run {
            throw ParkingNotFoundException("Registro de veiculo estacionado com placa ${parkingEvent.licensePlate} nao encontrado")
        }
    }
}