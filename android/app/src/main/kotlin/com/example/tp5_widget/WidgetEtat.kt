
package com.example.tp5_widget

import android.content.Context
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.appwidget.updateAll

// Les clés qui permettent de stocker les informations du widget
object CleWidget {
    val TITRE = stringPreferencesKey("titre")
    val VALEUR = floatPreferencesKey("valeur")
    val UNITE = stringPreferencesKey("unite")
    val SEUIL = floatPreferencesKey("seuil")
    val HEURE = longPreferencesKey("heure")
}

object WidgetMaj {

    // Retourne le nombre de widgets installés sur l'écran d'accueil
    suspend fun nombre(context: Context): Int {
        return GlanceAppWidgetManager(context)
            .getGlanceIds(MesureWidget::class.java)
            .size
    }

    // Enregistre une nouvelle mesure et actualise les widgets
    suspend fun enregistrer(
        context: Context,
        valeur: Double,
        titre: String? = null,
        unite: String? = null,
        seuil: Double? = null
    ): Int {

        // Récupérer tous les widgets installés
        val ids = GlanceAppWidgetManager(context)
            .getGlanceIds(MesureWidget::class.java)

        // Mettre à jour l'état de chaque widget
        ids.forEach { id ->

            updateAppWidgetState(context, id) { prefs ->

                prefs[CleWidget.VALEUR] = valeur.toFloat()
                prefs[CleWidget.HEURE] = System.currentTimeMillis()

                if (titre != null) {
                    prefs[CleWidget.TITRE] = titre
                }

                if (unite != null) {
                    prefs[CleWidget.UNITE] = unite
                }

                if (seuil != null) {
                    prefs[CleWidget.SEUIL] = seuil.toFloat()
                }
            }
        }

        // Demander à Glance de redessiner les widgets
        MesureWidget().updateAll(context)

        // Retourner le nombre de widgets actualisés
        return ids.size
    }
}
