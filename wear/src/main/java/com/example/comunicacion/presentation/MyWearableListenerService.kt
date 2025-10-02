package com.example.comunicacion.presentation

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.DataMapItem
import com.google.android.gms.wearable.WearableListenerService

class MyWearableListenerService : WearableListenerService() {

    private val TAG = "WearableLS"
    private val NOTIFICATION_PATH = "/notification_path"
    private val MESSAGE_KEY = "message_key"
    private val CHANNEL_ID = "wearable_notification_channel"
    private val NOTIFICATION_ID = (System.currentTimeMillis() % 10000).toInt()

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "MyWearableListenerService: onCreate() - Servicio iniciado.")
    }

    override fun onDataChanged(dataEvents: DataEventBuffer) {
        super.onDataChanged(dataEvents)
        Log.d(TAG, "MyWearableListenerService: onDataChanged() - Eventos recibidos: ${dataEvents.count}")

        for (event in dataEvents) {
            if (event.type == com.google.android.gms.wearable.DataEvent.TYPE_CHANGED) {
                val dataItem = event.dataItem
                if (dataItem.uri.path == NOTIFICATION_PATH) {
                    val dataMapItem = DataMapItem.fromDataItem(dataItem)
                    val title = dataMapItem.dataMap.getString("title")
                    val message = dataMapItem.dataMap.getString(MESSAGE_KEY)

                    Log.d(TAG, "MyWearableListenerService: Dato recibido - Título: $title, Mensaje: $message")
                    if (title != null && message != null) {
                        displayNotification(title, message)
                    }
                } else {
                    Log.d(TAG, "MyWearableListenerService: DataItem con ruta diferente: ${dataItem.uri.path}")
                }
            } else {
                Log.d(TAG, "MyWearableListenerService: Evento de dato de tipo no esperado: ${event.type}")
            }
        }
    }    private fun displayNotification(title: String, message: String) {
        val notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Notificaciones desde el Teléfono",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notificaciones enviadas desde la aplicación móvil."
                enableVibration(true)
                setShowBadge(true)
            }
            notificationManager.createNotificationChannel(channel)
            Log.d(TAG, "MyWearableListenerService: Canal de notificación creado/verificado.")
        }

        // Crear una acción para la notificación
        val intent = packageManager.getLaunchIntentForPackage(packageName)?.apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notificationBuilder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setVibrate(longArrayOf(0, 500))
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setOngoing(false)
            .extend(NotificationCompat.WearableExtender()
                .setHintShowBackgroundOnly(false)
                .setDismissalId(System.currentTimeMillis().toString())
            )

        notificationManager.notify(NOTIFICATION_ID, notificationBuilder.build())
        Log.d(TAG, "MyWearableListenerService: Notificación '$title' mostrada.")
    }
}