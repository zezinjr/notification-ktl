package com.example.notification_ktl

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class MainActivity : ComponentActivity() {

    private val solicitarPermissao =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { permitido ->

            if (permitido) {
                enviarNotificacao(
                    "canal_high",
                    NotificationCompat.PRIORITY_HIGH
                )
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Button(
                    onClick = {
                        verificarPermissao(
                            "canal_min",
                            NotificationCompat.PRIORITY_MIN
                        )
                    }
                ) {
                    Text("Prioridade MIN")
                }

                Button(
                    onClick = {
                        verificarPermissao(
                            "canal_low",
                            NotificationCompat.PRIORITY_LOW
                        )
                    }
                ) {
                    Text("Prioridade LOW")
                }

                Button(
                    onClick = {
                        verificarPermissao(
                            "canal_default",
                            NotificationCompat.PRIORITY_DEFAULT
                        )
                    }
                ) {
                    Text("Prioridade DEFAULT")
                }

                Button(
                    onClick = {
                        verificarPermissao(
                            "canal_high",
                            NotificationCompat.PRIORITY_HIGH
                        )
                    }
                ) {
                    Text("Prioridade HIGH")
                }
            }
        }
    }

    private fun verificarPermissao(
        canal: String,
        prioridade: Int
    ) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            if (checkSelfPermission(
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {

                solicitarPermissao.launch(
                    Manifest.permission.POST_NOTIFICATIONS
                )

                return
            }
        }

        enviarNotificacao(
            canal,
            prioridade
        )
    }

    private fun enviarNotificacao(
        canal: String,
        prioridade: Int
    ) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            if (checkSelfPermission(
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return
            }
        }

        val notificacao = NotificationCompat.Builder(
            this,
            canal
        )
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Teste de notificação")
            .setContentText("Prioridade: $prioridade")
            .setPriority(prioridade)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(this)
            .notify(
                System.currentTimeMillis().toInt(),
                notificacao
            )
    }
}