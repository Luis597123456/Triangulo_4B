package com.example.triangulomvp4b.Contratos


interface ContratoPentagono {
    interface Modelo {

        fun area(lados: List<Float>): Float

        fun perimetro(lados: List<Float>): Float

        fun tipo(lados: List<Float>): String

        fun valida(lados: List<Float>): Boolean

        fun esRegular(lados: List<Float>): Boolean
    }

    interface Vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showTipo(tipo: String)
        fun showError(msg: String)
        fun getLados(): List<Float?>
    }

    interface Presentador {
        fun calcularArea()
        fun calcularPerimetro()
        fun calcularTipo()
    }
}