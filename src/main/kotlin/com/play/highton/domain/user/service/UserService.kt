package com.play.highton.domain.user.service

import com.play.highton.domain.user.dto.UserProfileRequest
import com.play.highton.domain.user.dto.UserProfileResponse
import com.play.highton.domain.user.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository
) {

    fun getUser(request: UserProfileRequest): UserProfileResponse {
        val user = userRepository.findById(request.userId)?.let {  }
        return UserProfileResponse.from(user);
    }
}