package br.com.zuldigital.parking.exception.business

import br.com.zuldigital.parking.exception.BusinessException
import org.springframework.http.HttpStatus

class SpotAlreadyParkedException(message: String): BusinessException(message, HttpStatus.BAD_REQUEST)
