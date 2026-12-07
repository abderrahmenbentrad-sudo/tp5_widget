
package com.example.tp5_widget

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager

object SourceMesure {

    // Lire la température de la batterie en °C
    fun temperatureBatterie(context: Context): Double? {

        val etat = context.applicationContext.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        ) ?: return null

        // Android fournit la température en dixièmes de degré
        val dixiemes = etat.getIntExtra(
            BatteryManager.EXTRA_TEMPERATURE,
            Int.MIN_VALUE
        )

        return if (dixiemes == Int.MIN_VALUE) {
            null
        } else {
            dixiemes / 10.0
        }
    }

    // Lire la température et publier la mesure dans le widget
    suspend fun lireEtPublier(context: Context) {

        val t = temperatureBatterie(context) ?: return

        WidgetMaj.enregistrer(
            context,
            t,
            titre = "Batterie (démo)",
            unite = "°C"
        )
    }
}
