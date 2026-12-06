package com.example.kuzmenko.lb1.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.kuzmenko.lb1.background.cancelDemoWork
import com.example.kuzmenko.lb1.background.scheduleDemoWork
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.kuzmenko.lb1.notifications.DemoNotifications

@Composable
fun BackgroundWorkDemo(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { _ ->

    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (Build.VERSION.SDK_INT >= 33) {
            Button(onClick = {
                val granted = ContextCompat.checkSelfPermission(
                    context, Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) {
                    permissionLauncher.launch(
                        Manifest.permission.POST_NOTIFICATIONS
                    )
                }
            }) {
                Text("Дозволити сповіщення")
            }
        }

        Button(onClick = { scheduleDemoWork(context) }) {
            Text("Запланувати завдання")
        }

        Button(onClick = { cancelDemoWork(context) }) {
            Text("Скасувати завдання")
        }

        Button(onClick = { DemoNotifications.show(context) }) {
            Text("Тестове сповіщення")
        }
    }
}
