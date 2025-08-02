package com.play.highton.domain.user.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Table(name = "users")
@Entity
class User {
    @Id
    var id: Long = 0L

    var nickname: String? = null

    var profileImageUrl: String? = null

    var introduction: String? = null

    var progress: Int? = 0
}