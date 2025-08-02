package com.play.highton.domain.user.dto

import javax.validation.constraints.NotNull

data class UserProfileRequest (
    @NotNull(message = "유저 아이디가 null입니다.")
    val userId: Long
)