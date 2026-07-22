package org.dreamsoftware.sporttracker

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform