package com.example.triangulomvp4b.Presentadores

import com.example.triangulomvp4b.Contratos.ContratoCirculo
import com.example.triangulomvp4b.Modelos.CirculoModelo

class CirculoPresentador(private val vista: ContratoCirculo.Vista) : ContratoCirculo.Presentador {
    private val modelo: ContratoCirculo.Modelo = CirculoModelo()

    private fun obtenerYValidarRadio(accion: (Float) -> Unit) {
        val radio = vista.getRadio()

        if (radio == null) {
            vista.showError("Captura un valor numérico para el radio.")
            return
        }

        if (modelo.valida(radio)) {
            accion(radio)
        } else {
            vista.showError("El radio debe ser un valor positivo.")
        }
    }

    override fun calcularArea() {
        obtenerYValidarRadio { radio ->
            val area = modelo.area(radio)
            vista.showArea(area)
        }
    }

    override fun calcularPerimetro() {
        obtenerYValidarRadio { radio ->
            val perimetro = modelo.perimetro(radio)
            vista.showPerimetro(perimetro)
        }
    }

    override fun mostrarTipo() {

        vista.showTipo(modelo.tipo())
    }
}