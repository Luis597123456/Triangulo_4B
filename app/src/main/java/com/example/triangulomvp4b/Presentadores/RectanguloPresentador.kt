package com.example.triangulomvp4b.Presentadores

import com.example.triangulomvp4b.Contratos.ContratoRectangulo
import com.example.triangulomvp4b.Modelos.RectanguloModelo

class RectanguloPresentador(private val vista: ContratoRectangulo.Vista) : ContratoRectangulo.Presentador {
    private val modelo: ContratoRectangulo.Modelo = RectanguloModelo()

    private fun obtenerYValidarDatos(accion: (Float, Float, Float, Float) -> Unit) {

        val l1 = vista.getLado1()
        val l2 = vista.getLado2()
        val l3 = vista.getLado3()
        val l4 = vista.getLado4()

        if (l1 == null || l2 == null || l3 == null || l4 == null) {
            vista.showError("Asegúrate de capturar los 4 lados con números válidos.")
            return
        }

        if (modelo.valida(l1, l2, l3, l4)) {
            accion(l1, l2, l3, l4)
        } else {
            vista.showError("Datos no válidos. Un Rectángulo requiere lados opuestos iguales (L1=L3 y L2=L4) y valores positivos.")
        }
    }

    override fun calcularArea() {
        obtenerYValidarDatos { l1, l2, l3, l4 ->
            val area = modelo.area(l1, l2, l3, l4)
            vista.showArea(area)
        }
    }

    override fun calcularPerimetro() {
        obtenerYValidarDatos { l1, l2, l3, l4 ->
            val perimetro = modelo.perimetro(l1, l2, l3, l4)
            vista.showPerimetro(perimetro)
        }
    }

    override fun calcularTipo() {
        obtenerYValidarDatos { l1, l2, l3, l4 ->
            val tipo = modelo.tipo(l1, l2, l3, l4)
            vista.showTipo(tipo)
        }
    }
}