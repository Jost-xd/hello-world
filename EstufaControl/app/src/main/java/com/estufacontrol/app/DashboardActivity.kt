package com.estufacontrol.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.estufacontrol.app.model.SensorData

/**
 * Dashboard do produtor/operador.
 * Exibe as leituras dos sensores e permite o acionamento remoto
 * de ventilação e irrigação.
 *
 * Nesta versão de rascunho os dados são simulados (SensorData.mock()).
 * Em módulos futuros, os valores serão obtidos via requisição
 * à API do servidor (Retrofit) e/ou stream MQTT em tempo real.
 */
class DashboardActivity : AppCompatActivity() {

    private var sensorData: SensorData = SensorData.mock()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        renderReadings()

        findViewById<Button>(R.id.btnVentilation).setOnClickListener {
            sensorData = sensorData.copy(ventilationOn = !sensorData.ventilationOn)
            val status = if (sensorData.ventilationOn) "ligada" else "desligada"
            Toast.makeText(this, "Ventilação $status", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnIrrigation).setOnClickListener {
            sensorData = sensorData.copy(irrigationOn = !sensorData.irrigationOn)
            val status = if (sensorData.irrigationOn) "ligada" else "desligada"
            Toast.makeText(this, "Irrigação $status", Toast.LENGTH_SHORT).show()
        }
    }

    private fun renderReadings() {
        findViewById<TextView>(R.id.textTemperature).text =
            "${sensorData.temperatureCelsius}°C"
        findViewById<TextView>(R.id.textHumidityAir).text =
            "${sensorData.airHumidityPercent}%"
        findViewById<TextView>(R.id.textHumiditySoil).text =
            "${sensorData.soilHumidityPercent}%"
    }
}
