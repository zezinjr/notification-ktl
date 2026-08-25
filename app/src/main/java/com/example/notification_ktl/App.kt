package com.example.notification_ktl

import android.app.Application
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationManagerCompat

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        criarCanal(
            id = "canal_min",
            nome = "Prioridade mínima",
            descricao = "Notificações de prioridade mínima",
            importancia = NotificationManagerCompat.IMPORTANCE_MIN
        )

        criarCanal(
            id = "canal_low",
            nome = "Prioridade baixa",
            descricao = "Notificações de prioridade baixa",
            importancia = NotificationManagerCompat.IMPORTANCE_LOW
        )

        criarCanal(
            id = "canal_default",
            nome = "Prioridade normal",
            descricao = "Notificações de prioridade normal",
            importancia = NotificationManagerCompat.IMPORTANCE_DEFAULT
        )

        criarCanal(
            id = "canal_high",
            nome = "Prioridade alta",
            descricao = "Notificações de prioridade alta",
            importancia = NotificationManagerCompat.IMPORTANCE_HIGH
        )
    }

    private fun criarCanal(
        id: String,
        nome: String,
        descricao: String,
        importancia: Int
    ) {

        val canal = NotificationChannelCompat.Builder(
            id,
            importancia
        )
            .setName(nome)
            .setDescription(descricao)
            .build()

        NotificationManagerCompat.from(this)
            .createNotificationChannel(canal)
    }
}