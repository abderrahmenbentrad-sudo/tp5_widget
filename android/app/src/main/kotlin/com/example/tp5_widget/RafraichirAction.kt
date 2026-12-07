package com.example.tp5_widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback

// Action exécutée lorsqu'on touche le bouton ↻
class RafraichirAction : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        // Lire la température de la batterie et actualiser le widget
        SourceMesure.lireEtPublier(context)
    }
}
