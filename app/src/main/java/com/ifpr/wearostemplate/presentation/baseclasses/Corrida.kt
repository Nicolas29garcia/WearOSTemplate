package com.ifpr.wearostemplate.presentation.baseclasses

data class Corrida(
    val id: String = "",
    val distancia: Double = 0.0,
    val tempo: Long = 0L,
    val data: String = ""
)