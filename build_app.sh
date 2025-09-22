#!/bin/bash

# Build script for Recurring Alarm App
# This script sets up JDK 17 and builds the Android APK

echo "🚀 Setting up build environment..."

# Set JDK 17 for this build
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH

# Verify JDK version
echo "📋 Using Java version:"
java -version

# Check if Android SDK is available
if [ -z "$ANDROID_HOME" ]; then
    echo "⚠️  ANDROID_HOME not set. You may need to:"
    echo "   1. Install Android Studio"
    echo "   2. Set ANDROID_HOME environment variable"
    echo "   3. Update local.properties with your SDK path"
    echo ""
fi

# Make gradlew executable
chmod +x ./gradlew

echo ""
echo "🔨 Building Android APK..."
echo "================================"

# Build the debug APK
./gradlew assembleDebug

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Build successful!"
    echo "📦 APK location: app/build/outputs/apk/debug/"
    echo ""
    echo "To install on device:"
    echo "   adb install app/build/outputs/apk/debug/app-debug.apk"
else
    echo ""
    echo "❌ Build failed. Check the error messages above."
    echo ""
    echo "Common fixes:"
    echo "   1. Ensure Android SDK is installed and ANDROID_HOME is set"
    echo "   2. Update local.properties with correct SDK path"
    echo "   3. Check internet connection for dependency downloads"
fi
