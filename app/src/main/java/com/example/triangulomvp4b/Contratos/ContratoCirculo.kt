package com.example.triangulomvp4b.Contratos

interface ContratoCirculo {
    interface Modelo {

        fun area(radio: Float): Float

        fun perimetro(radio: Float): Float

        fun tipo(): String

        fun valida(radio: Float): Boolean
    }
    interface Vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showTipo(tipo: String)
        fun showError(msg: String)
        fun getRadio(): Float?
    }

    interface Presentador {
        fun calcularArea()
        fun calcularPerimetro()
        fun mostrarTipo()
    }

}