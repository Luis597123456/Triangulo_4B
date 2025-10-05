package com.example.triangulomvp4b.Modelos

import com.example.triangulomvp4b.Contratos.ContratoPentagono
import kotlin.math.PI
import kotlin.math.tan


class PentagonoModelo : ContratoPentagono.Modelo {


    override fun area(lados: List<Float>): Float {

        val lado = lados[0]

        val angulo36 = (36.0 * PI / 180.0).toFloat() // Convertir 36 grados a radianes
        return (5 * lado * lado) / (4 * tan(angulo36))
    }


    override fun perimetro(lados: List<Float>): Float {
        return lados.sum()
    }


    override fun tipo(lados: List<Float>): String {
        return if (esRegular(lados)) {
            "Pentágono Regular"
        } else {
            "Pentágono Irregular"
        }
    }

    override fun esRegular(lados: List<Float>): Boolean {
        if (lados.isEmpty()) return false
        val primerLado = lados[0]
        // Compara cada lado con el primero.
        return lados.all { it == primerLado }
    }


    override fun valida(lados: List<Float>): Boolean {
        // Asegura que haya 5 valores y que todos sean positivos.
        return lados.size == 5 && lados.all { it > 0 }
    }
}
