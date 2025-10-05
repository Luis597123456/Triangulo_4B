package com.example.triangulomvp4b.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulomvp4b.Contratos.ContratoPentagono
import com.example.triangulomvp4b.Presentadores.PentagonoPresentador
import com.example.triangulomvp4b.R

class PentagonoActivity : AppCompatActivity(), ContratoPentagono.Vista {

    private lateinit var edtLados: List<EditText>
    private lateinit var txvRes: TextView
    private lateinit var presentador: ContratoPentagono.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.pentagono)

        edtLados = listOf(
            findViewById(R.id.edl1),
            findViewById(R.id.edl2),
            findViewById(R.id.edl3),
            findViewById(R.id.edl4),
            findViewById(R.id.edl5)
        )
        val btnArea = findViewById<Button>(R.id.btnAreaPent)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetroPent)
        val btnTipo = findViewById<Button>(R.id.btnTipoPent)
        txvRes = findViewById(R.id.txvResPent)

        presentador = PentagonoPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPerimetro.setOnClickListener { presentador.calcularPerimetro() }
        btnArea.setOnClickListener { presentador.calcularArea() }
        btnTipo.setOnClickListener { presentador.calcularTipo() }
    }


    override fun getLados(): List<Float?> {
        return edtLados.map { it.text.toString().toFloatOrNull() }
    }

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