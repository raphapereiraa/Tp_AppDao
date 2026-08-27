package br.unisanta.appdao.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.appdao.R
import br.unisanta.appdao.dao.ImcDao

class ImcActivity : AppCompatActivity(R.layout.activity_imc) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val edtPeso = findViewById<EditText>(R.id.edt_peso)
        val edtAltura = findViewById<EditText>(R.id.edt_altura)
        val btnCalcularImc = findViewById<Button>(R.id.btn_calcular_imc)
        val dao = ImcDao()

        btnCalcularImc.setOnClickListener {
            val pesoTexto = edtPeso.text.toString()
            val alturaTexto = edtAltura.text.toString()
            if (pesoTexto.isEmpty() || alturaTexto.isEmpty()) {
                Toast.makeText(this, "Preencha peso e altura", Toast.LENGTH_SHORT).show()
            } else {
                val peso = pesoTexto.toDouble()
                val altura = alturaTexto.toDouble()
                dao.salvar(peso, altura)
                val intent = Intent(this, ResultadoImcActivity::class.java)
                startActivity(intent)
            }
        }
    }
}