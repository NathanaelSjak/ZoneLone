import android.app.AlarmManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.PowerManager
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import edu.bluejack24_1.zonelone.activities.AlarmActivity
import edu.bluejack24_1.zonelone.receivers.AlarmReceiver
import java.util.*
import android.provider.Settings

class AlarmViewModel : ViewModel() {

    private val _alarmTimes = MutableLiveData<List<String>>(emptyList())  // List of alarms
    val alarmTimes: LiveData<List<String>> get() = _alarmTimes

    // Update LiveData to add a new alarm
    fun addAlarmTime(hour: Int, minute: Int) {
        val newTime = String.format("%02d:%02d", hour, minute)
        _alarmTimes.value = _alarmTimes.value?.plus(newTime)
    }

    fun deleteAlarm(context: Context, time: String) {
        _alarmTimes.value = _alarmTimes.value?.filterNot { it == time }

        // Also cancel the alarm from the AlarmManager
        val hourMinute = time.split(":").map { it.toInt() }
        cancelAlarm(context, hourMinute[0], hourMinute[1])
    }

    private fun cancelAlarm(context: Context, hour: Int, minute: Int) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, AlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            (hour * 60 + minute),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)  // Cancel the alarm
    }

    // Show a time picker dialog and set the alarm time
    fun showTimePickerDialog(context: Context, onTimeSet: (Int, Int) -> Unit) {
        val calendar = Calendar.getInstance()
        val timePickerDialog = TimePickerDialog(
            context,
            { _, hour: Int, minute: Int ->
                onTimeSet(hour, minute)
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            true
        )
        timePickerDialog.show()
    }

    // Set the alarm at the specified hour and minute
    fun setAlarm(context: Context, hour: Int, minute: Int) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            if (!alarmManager.canScheduleExactAlarms()) {
                return
            }
        }
        // Set the alarm time
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
        }

        // Create a unique request code based on the time (you can also use UUID for more uniqueness)
        val requestCode = (hour * 60 + minute)  // Unique request code for each alarm based on time

        // Get the AlarmManager system service
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        // Create an intent that will be broadcasted when the alarm goes off
        val intent = Intent(context, AlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,  // Use unique requestCode for each alarm
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Set the alarm to go off at the specified time
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, calendar.timeInMillis, pendingIntent)
        } else {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.timeInMillis, pendingIntent)
        }

        // Add the alarm time to the list
        addAlarmTime(hour, minute)
    }

    private fun checkBatteryOptimization(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
            val packageName = context.packageName

            if (!pm.isIgnoringBatteryOptimizations(packageName)) {
                val intent = Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
                context.startActivity(intent)
            }
        }
    }
}

