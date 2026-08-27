package br.unisanta.appdao.view

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.appdao.R
import br.unisanta.appdao.dao.AlunoDao
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AlunoActivity : AppCompatActivity(R.layout.activity_aluno) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txvNomeAluno = findViewById<TextView>(R.id.txv_nome_aluno)
        val txvTurmaAluno = findViewById<TextView>(R.id.txv_turma_aluno)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)
        val btnMatricula = findViewById<Button>(R.id.btn_matricula)
        val txvMatricula = findViewById<TextView>(R.id.txv_matricula)
        val fabAvancaImc = findViewById<FloatingActionButton>(R.id.fab_avanca_imc)

        val dao = AlunoDao()
        txvNomeAluno.setText("Nome: ${dao.buscar()?.nome}")
        txvTurmaAluno.setText("Turma: ${dao.buscar()?.turma}")
        fabVolta.setOnClickListener {
            finish()
        }
        btnMatricula.setOnClickListener {
            val matricula = (10000..99999).random()
            txvMatricula.text = "Matrícula: $matricula"
        }

        fabAvancaImc.setOnClickListener{
            val intent = Intent(this, ImcActivity:: class.java)
            startActivity(intent)
        }

    }
}