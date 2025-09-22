#!/bin/bash

# Automatic Android SDK Setup Script
# This installs the minimal Android SDK needed to build the app

echo "🚀 Setting up Android SDK..."

# Set up directories
ANDROID_HOME="$HOME/Library/Android/sdk"
CMDTOOLS_VERSION="13114758"
CMDTOOLS_URL="https://dl.google.com/android/repository/commandlinetools-mac-${CMDTOOLS_VERSION}_latest.zip"

echo "📁 Creating Android SDK directory: $ANDROID_HOME"
mkdir -p "$ANDROID_HOME"
cd "$ANDROID_HOME"

# Download command line tools
echo "⬇️  Downloading Android command line tools..."
if curl -L -o "commandlinetools.zip" "$CMDTOOLS_URL"; then
    echo "✅ Download successful"
else
    echo "❌ Download failed. Please check your internet connection."
    exit 1
fi

# Extract and organize
echo "📦 Extracting command line tools..."
unzip -q commandlinetools.zip
rm commandlinetools.zip

# Create proper directory structure
mkdir -p cmdline-tools/latest
if [ -d "cmdline-tools" ] && [ "$(ls -A cmdline-tools | grep -v latest | wc -l)" -gt 0 ]; then
    mv cmdline-tools/* cmdline-tools/latest/ 2>/dev/null
    # Remove any empty directories that might have been created
    find cmdline-tools -type d -empty -delete 2>/dev/null
fi

# Set environment for this session
export ANDROID_HOME="$ANDROID_HOME"
export PATH="$PATH:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools"

echo "🔧 Setting up SDK components..."

# Accept licenses
echo "📄 Accepting Android SDK licenses..."
yes | "$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager" --licenses >/dev/null 2>&1

# Install required SDK components
echo "📦 Installing required SDK components..."
"$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager" --install \
    "platform-tools" \
    "platforms;android-34" \
    "build-tools;34.0.0"

if [ $? -eq 0 ]; then
    echo "✅ SDK components installed successfully"
else
    echo "❌ Failed to install SDK components"
    exit 1
fi

# Update local.properties
echo "📝 Updating local.properties..."
cd "/Users/jordi.masramon/dev/RecurringAlarmApp"
echo "sdk.dir=$ANDROID_HOME" > local.properties

echo ""
echo "🎉 Android SDK setup complete!"
echo ""
echo "📋 Summary:"
echo "   • Android SDK location: $ANDROID_HOME"
echo "   • Platform: Android 34 (Android 14)"
echo "   • Build tools: 34.0.0"
echo "   • Platform tools: latest"
echo ""
echo "🔨 Ready to build! Run: ./build_app.sh"
echo ""
echo "💡 To make Android tools available in all terminal sessions, add this to ~/.zshrc:"
echo "   export ANDROID_HOME=$ANDROID_HOME"
echo "   export PATH=\$PATH:\$ANDROID_HOME/cmdline-tools/latest/bin:\$ANDROID_HOME/platform-tools"
