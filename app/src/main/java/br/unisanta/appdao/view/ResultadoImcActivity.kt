package br.unisanta.appdao.view

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.appdao.R
import br.unisanta.appdao.dao.ImcDao
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ResultadoImcActivity : AppCompatActivity(R.layout.activity_resultado_imc) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        val txvResultado = findViewById<TextView>(R.id.txv_resultado)
        val txvVeredito = findViewById<TextView>(R.id.txv_veredito)
        val fabEncerra = findViewById<FloatingActionButton>(R.id.fab_encerra)
        val dao = ImcDao()

        val imcSalvo = dao.buscar()
        if (imcSalvo != null) {
            val imc = imcSalvo.peso / (imcSalvo.altura * imcSalvo.altura)
            val classificacao = when {
                imc < 18.5 -> "Abaixo do peso"
                imc < 25.0 -> "Peso ideal"
                imc < 30.0 -> "Sobrepeso"
                else -> "Obesidade"
            }

            txvResultado.text = "IMC do Usuário: %.2f".format(imc)
            txvVeredito.text = "Veredito: $classificacao"
        }
        fabEncerra.setOnClickListener {
            finish()
        }
    }
}