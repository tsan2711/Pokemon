#!/bin/bash

# Script để mở trang web trong Chrome trên Android Emulator
# Sử dụng: ./open_in_emulator.sh [port]

PORT=${1:-8000}
URL="http://10.0.2.2:$PORT"

echo "📱 Opening WebPokemon in Chrome on Android Emulator..."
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
    echo "   Vui lòng khởi động emulator hoặc kết nối thiết bị thật."
    exit 1
fi

echo "✅ Tìm thấy $DEVICES thiết bị Android"
echo "🌐 URL: $URL"
echo ""

# Kiểm tra Chrome đã cài chưa
CHROME_INSTALLED=$(adb shell pm list packages | grep -i chrome | wc -l)
if [ $CHROME_INSTALLED -eq 0 ]; then
    echo "⚠️  Chrome chưa được cài đặt trên emulator."
    echo "   Đang cố gắng mở với browser mặc định..."
    echo ""
fi

# Mở Chrome với URL
echo "🚀 Đang mở Chrome..."
adb shell am start -a android.intent.action.VIEW -d "$URL"

echo ""
echo "✅ Đã mở Chrome với URL: $URL"
echo ""
echo "💡 Lưu ý:"
echo "   - Đảm bảo local server đang chạy (./start_server.sh)"
echo "   - Nếu không load được, kiểm tra server có đang chạy không"
echo "   - URL 10.0.2.2 là IP đặc biệt của emulator để truy cập localhost"
echo ""

