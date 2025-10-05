package com.example.triangulomvp4b.Presentadores

import com.example.triangulomvp4b.Contratos.ContratoPentagono
import com.example.triangulomvp4b.Modelos.PentagonoModelo

class PentagonoPresentador(private val vista: ContratoPentagono.Vista) : ContratoPentagono.Presentador {
    private val modelo: ContratoPentagono.Modelo = PentagonoModelo()

    private fun obtenerYValidarDatos(accion: (List<Float>) -> Unit) {
        val ladosOpt = vista.getLados()

        if (ladosOpt.size != 5 || ladosOpt.any { it == null }) {
            vista.showError("Asegúrate de capturar los 5 lados con números válidos.")
            return
        }


        val lados = ladosOpt.filterNotNull()

        if (modelo.valida(lados)) {
            accion(lados)
        } else {
            vista.showError("Datos no válidos. Todos los lados deben ser valores positivos.")
        }
    }

    override fun calcularArea() {
        obtenerYValidarDatos { lados ->
            if (modelo.esRegular(lados)) {
                val area = modelo.area(lados)
                vista.showArea(area)
            } else {
                vista.showError("Para calcular el Área se requiere que sea un Pentágono Regular (lados iguales).")
            }
        }
    }

    override fun calcularPerimetro() {
        obtenerYValidarDatos { lados ->
            val perimetro = modelo.perimetro(lados)
            vista.showPerimetro(perimetro)
        }
    }

    override fun calcularTipo() {
        obtenerYValidarDatos { lados ->
            val tipo = modelo.tipo(lados)
            vista.showTipo(tipo)
        }
    }
}