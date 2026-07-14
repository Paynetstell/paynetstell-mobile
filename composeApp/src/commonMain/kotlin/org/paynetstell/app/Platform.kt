package org.paynetstell.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform