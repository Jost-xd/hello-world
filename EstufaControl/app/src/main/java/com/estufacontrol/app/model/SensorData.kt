package com.estufacontrol.app.model

/**
 * Representa a leitura dos sensores de uma estufa em um dado instante.
 * Nesta versão de rascunho os dados são simulados (mock);
 * nos módulos seguintes serão substituídos por dados reais
 * obtidos via API/MQTT do servidor.
 */
data class SensorData(
    val temperatureCelsius: Double,
    val airHumidityPercent: Double,
    val soilHumidityPercent: Double,
    val ventilationOn: Boolean = false,
    val irrigationOn: Boolean = false
) {
    companion object {
        fun mock(): SensorData = SensorData(
            temperatureCelsius = 26.0,
            airHumidityPercent = 68.0,
            soilHumidityPercent = 41.0,
            ventilationOn = true,
            irrigationOn = false
        )
    }
}

/**
 * Limites de alerta configuráveis pelo administrador.
 */
data class AlertThresholds(
    val maxTemperature: Double = 30.0,
    val minSoilHumidity: Double = 30.0,
    val minAirHumidity: Double = 50.0
)
