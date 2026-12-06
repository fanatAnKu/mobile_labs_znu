package com.example.kuzmenko.lb1.background

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.kuzmenko.lb1.notifications.DemoNotifications


class DemoWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        Log.d("DemoWorker", "Worker started. ID: $id")
        Log.d("DemoWorker", "Work completed successfully")
        DemoNotifications.show(applicationContext)
        return Result.success()
    }
}