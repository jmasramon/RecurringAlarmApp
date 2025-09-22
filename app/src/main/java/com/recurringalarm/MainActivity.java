package com.recurringalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText intervalInput;
    private Button startButton;
    private Button stopButton;
    private TextView statusText;
    private TextView nextAlarmLabel;
    private TextView nextAlarmTime;
    
    private SharedPreferences prefs;
    private AlarmManager alarmManager;
    private PendingIntent alarmPendingIntent;
    private Handler uiHandler;
    private Runnable updateCountdownRunnable;
    
    private static final String PREFS_NAME = "RecurringAlarmPrefs";
    private static final String KEY_ALARM_ACTIVE = "alarm_active";
    private static final String KEY_ALARM_INTERVAL = "alarm_interval";
    private static final String KEY_NEXT_ALARM_TIME = "next_alarm_time";
    private static final int ALARM_REQUEST_CODE = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        initializePreferences();
        setupClickListeners();
        updateUI();
        startCountdownUpdater();
    }
    
    private void initializeViews() {
        intervalInput = findViewById(R.id.intervalInput);
        startButton = findViewById(R.id.startButton);
        stopButton = findViewById(R.id.stopButton);
        statusText = findViewById(R.id.statusText);
        nextAlarmLabel = findViewById(R.id.nextAlarmLabel);
        nextAlarmTime = findViewById(R.id.nextAlarmTime);
        
        alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        uiHandler = new Handler();
    }
    
    private void initializePreferences() {
        prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        
        // Restore saved interval
        int savedInterval = prefs.getInt(KEY_ALARM_INTERVAL, 45);
        intervalInput.setText(String.valueOf(savedInterval));
    }
    
    private void setupClickListeners() {
        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAlarm();
            }
        });
        
        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopAlarm();
            }
        });
    }
    
    private void startAlarm() {
        String intervalText = intervalInput.getText().toString().trim();
        if (intervalText.isEmpty()) {
            Toast.makeText(this, "Please enter an interval", Toast.LENGTH_SHORT).show();
            return;
        }
        
        int interval;
        try {
            interval = Integer.parseInt(intervalText);
            if (interval < 1) {
                Toast.makeText(this, "Interval must be at least 1 second", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Save preferences
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(KEY_ALARM_ACTIVE, true);
        editor.putInt(KEY_ALARM_INTERVAL, interval);
        editor.apply();
        
        // Create alarm intent
        Intent alarmIntent = new Intent(this, AlarmReceiver.class);
        alarmIntent.setAction("com.recurringalarm.ALARM_ACTION");
        alarmPendingIntent = PendingIntent.getBroadcast(this, ALARM_REQUEST_CODE, alarmIntent, 
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        
        // Schedule the first alarm
        scheduleNextAlarm(interval);
        
        updateUI();
        Toast.makeText(this, "Alarm started! Interval: " + interval + " seconds", Toast.LENGTH_SHORT).show();
    }
    
    private void stopAlarm() {
        if (alarmManager != null && alarmPendingIntent != null) {
            alarmManager.cancel(alarmPendingIntent);
        }
        
        // Clear preferences
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(KEY_ALARM_ACTIVE, false);
        editor.remove(KEY_NEXT_ALARM_TIME);
        editor.apply();
        
        updateUI();
        Toast.makeText(this, "Alarm stopped", Toast.LENGTH_SHORT).show();
    }
    
    private void scheduleNextAlarm(int intervalSeconds) {
        long triggerTime = System.currentTimeMillis() + (intervalSeconds * 1000);
        
        // Save next alarm time
        SharedPreferences.Editor editor = prefs.edit();
        editor.putLong(KEY_NEXT_ALARM_TIME, triggerTime);
        editor.apply();
        
        // Schedule exact alarm
        if (alarmManager != null) {
            try {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    alarmPendingIntent
                );
            } catch (SecurityException e) {
                // Fallback for devices that don't allow exact alarms
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    alarmPendingIntent
                );
            }
        }
    }
    
    public void scheduleNextAlarmFromReceiver() {
        boolean isActive = prefs.getBoolean(KEY_ALARM_ACTIVE, false);
        if (isActive) {
            int interval = prefs.getInt(KEY_ALARM_INTERVAL, 45);
            
            // Create new alarm intent
            Intent alarmIntent = new Intent(this, AlarmReceiver.class);
            alarmIntent.setAction("com.recurringalarm.ALARM_ACTION");
            alarmPendingIntent = PendingIntent.getBroadcast(this, ALARM_REQUEST_CODE, alarmIntent, 
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                
            scheduleNextAlarm(interval);
        }
    }
    
    private void updateUI() {
        boolean isActive = prefs.getBoolean(KEY_ALARM_ACTIVE, false);
        
        startButton.setEnabled(!isActive);
        stopButton.setEnabled(isActive);
        
        if (isActive) {
            statusText.setText("Alarm is active");
            statusText.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            nextAlarmLabel.setVisibility(View.VISIBLE);
            nextAlarmTime.setVisibility(View.VISIBLE);
        } else {
            statusText.setText("Alarm not active");
            statusText.setTextColor(getResources().getColor(android.R.color.darker_gray));
            nextAlarmLabel.setVisibility(View.GONE);
            nextAlarmTime.setVisibility(View.GONE);
        }
    }
    
    private void startCountdownUpdater() {
        updateCountdownRunnable = new Runnable() {
            @Override
            public void run() {
                updateCountdown();
                uiHandler.postDelayed(this, 1000); // Update every second
            }
        };
        uiHandler.post(updateCountdownRunnable);
    }
    
    private void updateCountdown() {
        boolean isActive = prefs.getBoolean(KEY_ALARM_ACTIVE, false);
        if (!isActive) {
            return;
        }
        
        long nextAlarmTimeMs = prefs.getLong(KEY_NEXT_ALARM_TIME, 0);
        if (nextAlarmTimeMs > 0) {
            long currentTime = System.currentTimeMillis();
            long remainingTime = nextAlarmTimeMs - currentTime;
            
            if (remainingTime > 0) {
                int seconds = (int) (remainingTime / 1000);
                nextAlarmTime.setText(seconds + " seconds");
            } else {
                nextAlarmTime.setText("0 seconds");
            }
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        updateUI();
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (updateCountdownRunnable != null) {
            uiHandler.removeCallbacks(updateCountdownRunnable);
        }
    }
}
