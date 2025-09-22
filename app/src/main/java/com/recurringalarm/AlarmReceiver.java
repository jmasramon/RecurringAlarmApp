package com.recurringalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class AlarmReceiver extends BroadcastReceiver {
    private static final String PREFS_NAME = "RecurringAlarmPrefs";
    private static final String KEY_ALARM_ACTIVE = "alarm_active";
    private static final String KEY_ALARM_INTERVAL = "alarm_interval";

    @Override
    public void onReceive(Context context, Intent intent) {
        if ("com.recurringalarm.ALARM_ACTION".equals(intent.getAction())) {
            // Check if alarm is still active
            SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            boolean isActive = prefs.getBoolean(KEY_ALARM_ACTIVE, false);
            
            if (isActive) {
                // Start the alarm service to handle notification and sound
                Intent serviceIntent = new Intent(context, AlarmService.class);
                context.startService(serviceIntent);
                
                // Schedule the next alarm
                int interval = prefs.getInt(KEY_ALARM_INTERVAL, 45);
                AlarmScheduler.scheduleNextAlarm(context, interval);
            }
        }
    }
}
