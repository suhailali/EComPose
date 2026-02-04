package com.finalgames.ecompose

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform