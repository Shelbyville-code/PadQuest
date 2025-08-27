package com.vincent.padquest.ui.repository

import com.vincent.padquest.ui.data.UserDao
import com.vincent.padquest.ui.model.User


class UserRepository(private val userDao: UserDao) {
    suspend fun registerUser(user: User) {
        userDao.registerUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.loginUser(email, password)
    }
}