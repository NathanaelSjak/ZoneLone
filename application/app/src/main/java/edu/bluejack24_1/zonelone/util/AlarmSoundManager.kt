package edu.bluejack24_1.zonelone.util

import android.content.Context
import android.media.MediaPlayer
import edu.bluejack24_1.zonelone.R

object AlarmSoundManager {
    private var mediaPlayer: MediaPlayer? = null

    fun playAlarm(context: Context) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context, R.raw.alarmclockearrape)
            mediaPlayer?.isLooping = true
        }
        mediaPlayer?.start()
    }

    fun stopAlarm() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
