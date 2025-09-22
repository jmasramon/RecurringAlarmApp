# Recurring Alarm App

A simple Android app for setting up recurring short-term alarms. Perfect for productivity techniques like the Pomodoro Technique or any scenario where you need periodic reminders.

## Features

- Set custom alarm intervals (in seconds)
- Recurring alarms that automatically reschedule
- Visual and audio notifications
- Device vibration
- Persistent storage (alarms survive app restarts)
- Works offline (no network connectivity required)
- Automatic restart after device reboot

## Usage

1. **Set Interval**: Enter the desired interval in seconds (e.g., 45 for a 45-second recurring alarm)
2. **Start Alarm**: Tap "Start Alarm" to begin the recurring timer
3. **Monitor Status**: The app shows the current status and countdown to the next alarm
4. **Stop Alarm**: Tap "Stop Alarm" to cancel the recurring timer

## How It Works

The app uses Android's `AlarmManager` to schedule exact alarms that trigger at the specified intervals. When an alarm triggers:

1. A notification appears in the status bar
2. The device plays an alarm sound (3 short beeps)
3. The device vibrates
4. The next alarm is automatically scheduled

## Technical Features

- **Local Storage**: Uses `SharedPreferences` to store alarm configuration
- **Background Operation**: Alarms work even when the app is closed
- **Battery Optimization**: Uses efficient alarm scheduling methods
- **Android Compatibility**: Supports Android 5.0 (API 21) and above

## Building the App

### Prerequisites

- Android Studio
- Android SDK (API level 21 or higher)
- Java 8 or higher

### Build Steps

1. **Import Project**: Open Android Studio and import the project
2. **Sync Gradle**: Let Android Studio sync the Gradle files
3. **Build APK**: Use Build → Build Bundle(s)/APK(s) → Build APK(s)
4. **Install**: Connect your Android device and run the app

### Command Line Build (Alternative)

```bash
# Navigate to project directory
cd RecurringAlarmApp

# Build debug APK
./gradlew assembleDebug

# The APK will be in: app/build/outputs/apk/debug/
```

## Installation

### Method 1: Android Studio
1. Connect your Android device via USB
2. Enable "Developer Options" and "USB Debugging" on your device
3. Run the app from Android Studio

### Method 2: Manual APK Installation
1. Build the APK using the steps above
2. Transfer the APK file to your Android device
3. Enable "Unknown Sources" in device settings
4. Install the APK file

## Permissions

The app requires the following permissions:

- `SET_ALARM`: Schedule alarms
- `WAKE_LOCK`: Wake device for alarms
- `VIBRATE`: Device vibration
- `RECEIVE_BOOT_COMPLETED`: Restart alarms after reboot
- `SCHEDULE_EXACT_ALARM` / `USE_EXACT_ALARM`: Precise alarm timing

## Troubleshooting

### Alarms Not Working
- Check if the app has permission to schedule exact alarms
- Ensure the device is not in "Do Not Disturb" mode
- Check battery optimization settings for the app

### No Sound/Vibration
- Verify device volume settings
- Check notification settings for the app
- Ensure "Do Not Disturb" is not blocking notifications

### Alarms Stop After Device Restart
- The app should automatically restart alarms after reboot
- If not working, check if "Auto-start" permission is granted

## Customization

You can customize the app by modifying:

- **Alarm Sound**: Change `ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD` in `AlarmService.java`
- **Vibration Pattern**: Modify the pattern array in `AlarmService.java`
- **Notification Style**: Update notification settings in `AlarmService.java`
- **UI Design**: Modify `activity_main.xml` and color resources

## Version Information

- **Version**: 1.0
- **Target SDK**: 34 (Android 14)
- **Minimum SDK**: 21 (Android 5.0)
- **Language**: Java
- **Dependencies**: AndroidX libraries only (no external dependencies)

## License

This app is for personal use only. Feel free to modify and adapt for your needs.
