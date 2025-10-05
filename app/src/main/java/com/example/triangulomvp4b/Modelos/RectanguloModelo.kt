package com.example.triangulomvp4b.Modelos

import com.example.triangulomvp4b.Contratos.ContratoRectangulo

class RectanguloModelo : ContratoRectangulo.Modelo {


    override fun area(l1: Float, l2: Float, l3: Float, l4: Float): Float {

        return l1 * l2
    }


    override fun perimetro(l1: Float, l2: Float, l3: Float, l4: Float): Float {
        return l1 + l2 + l3 + l4
    }


    override fun tipo(l1: Float, l2: Float, l3: Float, l4: Float): String {

        if (l1 == l2) {
            return "Cuadrado"
        } else {
            return "Rectángulo"
        }
    }

    override fun valida(l1: Float, l2: Float, l3: Float, l4: Float): Boolean {

        if (l1 <= 0 || l2 <= 0 || l3 <= 0 || l4 <= 0) {
            return false
        }

        if (l1 == l3 && l2 == l4) {
            return true
        } else {
            return false
        }
    }
}