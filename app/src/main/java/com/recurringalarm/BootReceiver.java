package com.recurringalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class BootReceiver extends BroadcastReceiver {
    private static final String PREFS_NAME = "RecurringAlarmPrefs";
    private static final String KEY_ALARM_ACTIVE = "alarm_active";
    private static final String KEY_ALARM_INTERVAL = "alarm_interval";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction()) ||
            Intent.ACTION_MY_PACKAGE_REPLACED.equals(intent.getAction()) ||
            Intent.ACTION_PACKAGE_REPLACED.equals(intent.getAction())) {
            
            // Check if we had an active alarm before reboot
            SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            boolean wasActive = prefs.getBoolean(KEY_ALARM_ACTIVE, false);
            
            if (wasActive) {
                // Restart the recurring alarm
                int interval = prefs.getInt(KEY_ALARM_INTERVAL, 45);
                AlarmScheduler.scheduleNextAlarm(context, interval);
            }
        }
    }
}
