package com.example.triangulomvp4b.Vistas

import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulomvp4b.Contratos.ContratoCirculo
import com.example.triangulomvp4b.Presentadores.CirculoPresentador
import com.example.triangulomvp4b.R

class CirculoActivity : AppCompatActivity(), ContratoCirculo.Vista{

    // Componentes de la UI
    private lateinit var edtRadio: EditText
    private lateinit var txvRes: TextView
    private lateinit var presentador: ContratoCirculo.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.circulo)

        edtRadio = findViewById(R.id.edtRadio)
        val btnArea = findViewById<Button>(R.id.btnAreaCirc)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetroCirc)
        val btnTipo = findViewById<Button>(R.id.btnTipoCirc)
        txvRes = findViewById(R.id.txvResCirc)

        presentador = CirculoPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPerimetro.setOnClickListener { presentador.calcularPerimetro() }
        btnArea.setOnClickListener { presentador.calcularArea() }
        btnTipo.setOnClickListener { presentador.mostrarTipo() }
    }

    override fun getRadio(): Float? = edtRadio.text.toString().toFloatOrNull()

    override fun showArea(area: Float) {
        txvRes.text = "El área es: ${String.format("%.2f", area)}"
    }

    override fun showPerimetro(perimetro: Float) {
        txvRes.text = "El perímetro es: ${String.format("%.2f", perimetro)}"
    }

    override fun showTipo(tipo: String) {
        txvRes.text = "La figura es un: $tipo"
    }

    override fun showError(msg: String) {
        txvRes.text = "ERROR: $msg"
    }
}