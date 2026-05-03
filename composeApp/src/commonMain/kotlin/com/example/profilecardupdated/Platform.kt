package com.example.profilecardupdated

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform