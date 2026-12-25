package com.example.barkada

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
