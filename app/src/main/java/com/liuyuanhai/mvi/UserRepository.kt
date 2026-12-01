package com.liuyuanhai.mvi

import kotlinx.coroutines.delay

class UserRepository {
    suspend fun fetchUser(): User {
        delay(5_000)
        return User(userName = "张三")
    }
}
