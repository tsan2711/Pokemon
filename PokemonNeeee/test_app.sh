#!/bin/bash

echo "🔍 Testing Pokemon App..."

# Check if device is connected
if ! adb devices | grep -q "device$"; then
    echo "❌ No Android device connected. Please connect a device or start an emulator."
    exit 1
fi

echo "📱 Device connected. Installing APK..."

# Install APK
adb install -r app/build/outputs/apk/debug/app-debug.apk

if [ $? -eq 0 ]; then
    echo "✅ APK installed successfully!"
    
    # Launch the app
    echo "🚀 Launching Pokemon App..."
    adb shell am start -n com.example.pokemonneeee/.MainActivity
    
    # Wait a moment for the app to start
    sleep 3
    
    # Check if app is running
    if adb shell dumpsys activity activities | grep -q "com.example.pokemonneeee"; then
        echo "✅ App is running successfully!"
        echo "📋 App should now show Pokemon list with 12 Pokemon cards"
    else
        echo "❌ App may have crashed. Checking logs..."
        adb logcat -d | grep -E "(FATAL|AndroidRuntime|PokemonNeeee)" | tail -20
    fi
else
    echo "❌ Failed to install APK"
fi
