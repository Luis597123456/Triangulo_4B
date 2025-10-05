package com.example.triangulomvp4b.Modelos

import com.example.triangulomvp4b.Contratos.ContratoCirculo

import kotlin.math.PI

class CirculoModelo : ContratoCirculo.Modelo {

    private val PI_FLOAT = PI.toFloat()

    override fun area(radio: Float): Float {
        return PI_FLOAT * radio * radio
    }

    override fun perimetro(radio: Float): Float {
        return 2 * PI_FLOAT * radio
    }


    override fun tipo(): String {
        return "Círculo"
    }

    override fun valida(radio: Float): Boolean {
        return radio > 0
    }
}
