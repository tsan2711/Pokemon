#!/bin/bash

# Script test Deep Link cho Pokemon App
# Sử dụng: ./test_deep_link.sh [pokemon_id]

echo "=== POKEMON DEEP LINK TESTER ==="
echo ""

# Kiểm tra ADB
if ! command -v adb &> /dev/null; then
    echo "❌ ADB không được tìm thấy. Vui lòng cài đặt Android SDK."
    exit 1
fi

# Kiểm tra thiết bị kết nối
DEVICES=$(adb devices | grep -v "List of devices" | grep -v "^$" | wc -l)
if [ $DEVICES -eq 0 ]; then
    echo "❌ Không có thiết bị Android nào được kết nối."
    echo "   Vui lòng kết nối emulator hoặc thiết bị thật và bật USB Debugging."
    exit 1
fi

echo "✅ Tìm thấy $DEVICES thiết bị Android"
echo ""

# Lấy Pokemon ID từ tham số hoặc mặc định
POKEMON_ID=${1:-25}

echo "🎯 Testing Deep Link với Pokemon ID: $POKEMON_ID"
echo "📱 URL: pokemonapp://pokemon/pokemon/$POKEMON_ID"
echo ""

# Test Deep Link
echo "🚀 Đang gửi Deep Link..."
adb shell am start -a android.intent.action.VIEW -d "pokemonapp://pokemon/pokemon/$POKEMON_ID"

echo ""
echo "✅ Deep Link đã được gửi!"
echo ""
echo "📋 Kết quả mong đợi:"
echo "   - App sẽ mở và đi thẳng đến DetailFragment"
echo "   - Hiển thị thông tin Pokemon ID: $POKEMON_ID"
echo ""
echo "🔧 Các Pokemon ID phổ biến để test:"
echo "   1  - Bulbasaur"
echo "   4  - Charmander" 
echo "   7  - Squirtle"
echo "   25 - Pikachu"
echo "   39 - Jigglypuff"
echo ""
echo "💡 Sử dụng: ./test_deep_link.sh [pokemon_id]"
