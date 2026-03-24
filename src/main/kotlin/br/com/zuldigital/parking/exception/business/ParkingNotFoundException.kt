package br.com.zuldigital.parking.exception.business

import br.com.zuldigital.parking.exception.BusinessException
import org.springframework.http.HttpStatus

class ParkingNotFoundException(message: String): BusinessException(message, HttpStatus.BAD_REQUEST)
