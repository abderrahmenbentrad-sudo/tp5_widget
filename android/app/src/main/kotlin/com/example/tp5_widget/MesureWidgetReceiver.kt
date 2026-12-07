
package com.example.tp5_widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver

class MesureWidgetReceiver : GlanceAppWidgetReceiver() {

    override val glanceAppWidget: GlanceAppWidget = MesureWidget()

    // Premier widget posé : démarrer le travail périodique
    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        WidgetWorker.planifier(context)
    }

    // Dernier widget retiré : arrêter le travail périodique
    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        WidgetWorker.annuler(context)
    }
}
