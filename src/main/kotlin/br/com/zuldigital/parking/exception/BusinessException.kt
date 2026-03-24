package br.com.zuldigital.parking.exception

import org.springframework.http.HttpStatus

open class BusinessException(message: String, val httpStatus: HttpStatus): RuntimeException(message)