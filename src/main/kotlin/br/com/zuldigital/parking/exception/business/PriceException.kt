package br.com.zuldigital.parking.exception.business

import br.com.zuldigital.parking.exception.BusinessException
import org.springframework.http.HttpStatus

class PriceException(message: String): BusinessException(message, HttpStatus.UNPROCESSABLE_ENTITY)