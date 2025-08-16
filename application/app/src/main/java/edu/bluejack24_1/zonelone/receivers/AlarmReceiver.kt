package edu.bluejack24_1.zonelone.receivers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
import androidx.core.app.NotificationCompat
import edu.bluejack24_1.zonelone.R
import edu.bluejack24_1.zonelone.receivers.StopAlarmReceiver
import edu.bluejack24_1.zonelone.util.AlarmSoundManager

class AlarmReceiver : BroadcastReceiver() {

    private var mediaPlayer: MediaPlayer? = null
    private val notificationId = 1
    private val channelId = "alarm_channel"

    override fun onReceive(context: Context, intent: Intent) {
        // Show a toast to inform the user that the alarm is ringing
        Toast.makeText(context, "Alarm is ringing!", Toast.LENGTH_SHORT).show()

        // Play alarm sound
        playAlarmSound(context)

        // Vibrate the device
        triggerVibration(context)

        // Show notification with stop button
        showNotification(context)
    }

    // Function to play alarm sound
    private fun playAlarmSound(context: Context) {
        mediaPlayer = MediaPlayer.create(context, R.raw.alarmclockearrape)  // Replace with your actual sound file
        mediaPlayer?.start()
    }

    // Function to trigger device vibration
    private fun triggerVibration(context: Context) {
        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val vibrationEffect = VibrationEffect.createOneShot(60000, VibrationEffect.DEFAULT_AMPLITUDE)  // Vibrate for 1 second
            vibrator.vibrate(vibrationEffect)
        } else {
            vibrator.vibrate(60000)  // Vibrate for 1 second (older versions)
        }
    }

    // Function to show notification with stop button
    private fun showNotification(context: Context) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Create notification channel for Android O and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Alarm Notifications",
                NotificationManager.IMPORTANCE_HIGH
            )
            notificationManager.createNotificationChannel(channel)
        }

        // Create an intent to stop the alarm
        val stopIntent = Intent(context, StopAlarmReceiver::class.java)
        val stopPendingIntent = PendingIntent.getBroadcast(
            context,
            0,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Build the notification
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.square_logo)  // Replace with your app icon
            .setContentTitle("Alarm is ringing")
            .setContentText("Tap to stop the alarm")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOngoing(true)  // Makes the notification sticky
            .setAutoCancel(false)  // Prevents auto-cancel on tap
            .addAction(R.drawable.square_logo, "Stop Alarm", stopPendingIntent)  // Stop button action
            .build()

        // Show the notification
        notificationManager.notify(notificationId, notification)
    }

    // Function to stop the alarm
    fun stopAlarm(context: Context) {
        // Stop the alarm sound
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null

        // Cancel the notification
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(notificationId)
    }
}
