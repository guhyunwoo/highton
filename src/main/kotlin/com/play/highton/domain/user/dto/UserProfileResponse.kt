package com.play.highton.domain.user.dto

import com.play.highton.domain.user.domain.User

data class UserProfileResponse(
    val nickname: String?,
    val profileImageUrl: String?,
    val introduction: String?,
    val progress: Int
) {
    companion object {
        fun from(user: User): UserProfileResponse {
            return UserProfileResponse(
                nickname = user.nickname,
                profileImageUrl = user.profileImageUrl,
                introduction = user.introduction,
                progress = user.progress ?: 0
            )
        }
    }
}
