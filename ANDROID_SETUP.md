# Android SDK Setup Guide

Since the Android SDK is not installed on your system, you have two options to set it up:

## Option 1: Install Android Studio (Recommended)

### Step 1: Download Android Studio
1. Go to https://developer.android.com/studio
2. Download Android Studio for macOS
3. Install the .dmg file

### Step 2: Setup SDK
1. Open Android Studio
2. Go to Preferences → Appearance & Behavior → System Settings → Android SDK
3. Note the Android SDK Location (usually `/Users/yourname/Library/Android/sdk`)
4. Install SDK Platform 34 (Android 14) if not already installed

### Step 3: Update local.properties
Add this line to `local.properties` in your project:
```
sdk.dir=/Users/jordi.masramon/Library/Android/sdk
```

### Step 4: Set Environment Variables (Optional)
Add to your `~/.zshrc`:
```bash
export ANDROID_HOME=/Users/jordi.masramon/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools
```

## Option 2: Command Line Tools Only (Lightweight)

### Step 1: Download Command Line Tools
```bash
# Create Android SDK directory
mkdir -p ~/Library/Android/sdk
cd ~/Library/Android/sdk

# Download command line tools (replace with latest version URL)
curl -O https://dl.google.com/android/repository/commandlinetools-mac-10406996_latest.zip

# Extract
unzip commandlinetools-mac-*_latest.zip
rm commandlinetools-mac-*_latest.zip

# Move to correct location
mkdir -p cmdline-tools/latest
mv cmdline-tools/* cmdline-tools/latest/ 2>/dev/null || true
```

### Step 2: Accept Licenses and Install SDK
```bash
# Set environment
export ANDROID_HOME=~/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools

# Accept licenses
yes | sdkmanager --licenses

# Install required components
sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0"
```

### Step 3: Update local.properties
Add this line to `local.properties`:
```
sdk.dir=/Users/jordi.masramon/Library/Android/sdk
```

## After Setup

Once you have the Android SDK installed:

1. Update `local.properties` with your SDK path
2. Run the build script: `./build_app.sh`
3. The APK will be generated in `app/build/outputs/apk/debug/`

## Testing Your App

### On Device:
1. Enable Developer Options on your Android device
2. Enable USB Debugging
3. Connect via USB
4. Install: `adb install app/build/outputs/apk/debug/app-debug.apk`

### On Emulator (Android Studio):
1. Create an AVD (Android Virtual Device) in Android Studio
2. Run the emulator
3. Install the APK via drag-and-drop or adb

## Current Status

✅ **JDK 17** - Ready  
✅ **Project Structure** - Complete  
✅ **Build Configuration** - Ready  
⏳ **Android SDK** - Needs installation  

Once you complete the Android SDK setup, your recurring alarm app will be ready to build and install!
