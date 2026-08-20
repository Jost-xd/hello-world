package com.estufacontrol.app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.estufacontrol.app.model.AlertThresholds

/**
 * Painel do administrador.
 * Permite selecionar a estufa em supervisão, visualizar usuários,
 * limites de alerta configurados e sensores conectados, além de
 * acessar a geração de relatórios.
 *
 * Nesta versão de rascunho os dados são simulados. A persistência
 * (cadastro real de usuários, estufas e limites) será implementada
 * em módulos posteriores, junto ao backend.
 */
class AdminActivity : AppCompatActivity() {

    private val thresholds = AlertThresholds()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        val greenhouses = listOf("Estufa 1", "Estufa 2", "Estufa 3")
        val spinner = findViewById<Spinner>(R.id.spinnerGreenhouse)
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            greenhouses
        )

        findViewById<Button>(R.id.btnReports).setOnClickListener {
            Toast.makeText(
                this,
                "Exportação de relatórios será implementada em módulo futuro",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
