package com.example.triangulomvp4b.Contratos

interface ContratoRectangulo {
    interface Modelo {

        fun area(l1: Float, l2: Float, l3: Float, l4: Float): Float

        fun perimetro(l1: Float, l2: Float, l3: Float, l4: Float): Float

        fun tipo(l1: Float, l2: Float, l3: Float, l4: Float): String

        fun valida(l1: Float, l2: Float, l3: Float, l4: Float): Boolean
    }

    interface Vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showTipo(tipo: String)
        fun showError(msg: String)
        fun getLado1(): Float?
        fun getLado2(): Float?
        fun getLado3(): Float?
        fun getLado4(): Float?
    }

    interface Presentador {
        fun calcularArea()
        fun calcularPerimetro()
        fun calcularTipo()
    }
}


