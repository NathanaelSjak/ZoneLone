package edu.bluejack24_1.zonelone.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import edu.bluejack24_1.zonelone.util.AlarmSoundManager

class StopAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        AlarmSoundManager.stopAlarm()
    }
}
