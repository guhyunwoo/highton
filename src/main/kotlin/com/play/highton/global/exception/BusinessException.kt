package com.play.highton.global.exception

import com.play.highton.global.error.ErrorCode

abstract class BusinessException (
    val errorCode: ErrorCode
): RuntimeException()