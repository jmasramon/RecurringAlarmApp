#!/bin/bash

# Install Recurring Alarm App on Android Device
echo "📱 Installing Recurring Alarm App..."

# Set up Android SDK environment
export ANDROID_HOME=/Users/jordi.masramon/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/cmdline-tools/latest/bin

# Check if ADB is available
if ! command -v adb &> /dev/null; then
    echo "❌ ADB not found. Make sure Android SDK is properly installed."
    exit 1
fi

echo "🔍 Checking for connected devices..."
adb devices -l

DEVICES=$(adb devices | grep -v "List of devices" | grep -v "^$" | wc -l)

if [ $DEVICES -eq 0 ]; then
    echo ""
    echo "❌ No devices found. Please:"
    echo "   1. Connect your Android device via USB"
    echo "   2. Enable Developer Options (tap Build Number 7 times)"
    echo "   3. Enable USB Debugging in Developer Options"
    echo "   4. Authorize this computer when prompted"
    echo ""
    exit 1
fi

# Check for unauthorized devices
UNAUTHORIZED=$(adb devices | grep "unauthorized" | wc -l)
if [ $UNAUTHORIZED -gt 0 ]; then
    echo ""
    echo "⚠️  Device found but unauthorized. Please:"
    echo "   1. Check your phone screen for 'Allow USB debugging?' popup"
    echo "   2. Check 'Always allow from this computer'"
    echo "   3. Tap 'OK'"
    echo ""
    echo "Then run this script again."
    exit 1
fi

# Check if APK exists
APK_PATH="app/build/outputs/apk/debug/app-debug.apk"
if [ ! -f "$APK_PATH" ]; then
    echo "❌ APK not found. Please build the app first:"
    echo "   ./build_app.sh"
    exit 1
fi

echo ""
echo "🚀 Installing app on device..."
adb install -r "$APK_PATH"

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Installation successful!"
    echo ""
    echo "📱 Your Recurring Alarm app is now installed!"
    echo "   Look for 'Recurring Alarm' in your app drawer"
    echo ""
    echo "🎯 Usage:"
    echo "   1. Open the app"
    echo "   2. Enter interval in seconds (e.g., 45)"
    echo "   3. Tap 'Start Alarm'"
    echo "   4. Enjoy your recurring alerts!"
    echo ""
else
    echo ""
    echo "❌ Installation failed. Common fixes:"
    echo "   1. Make sure 'Install via USB' is enabled in Developer Options"
    echo "   2. If app already exists, it will be updated"
    echo "   3. Check that the device is properly authorized"
fi
