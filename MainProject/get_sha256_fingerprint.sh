#!/bin/bash

# Script để lấy SHA-256 fingerprint cho App Links verification
# Sử dụng: ./get_sha256_fingerprint.sh [keystore_path] [alias] [password]

echo "=== GET SHA-256 FINGERPRINT FOR APP LINKS ==="
echo ""

# Kiểm tra keytool
if ! command -v keytool &> /dev/null; then
    echo "❌ keytool không được tìm thấy. Vui lòng cài đặt Java JDK."
    exit 1
fi

# Lấy tham số hoặc sử dụng debug keystore mặc định
KEYSTORE_PATH=${1:-"$HOME/.android/debug.keystore"}
ALIAS=${2:-"androiddebugkey"}
PASSWORD=${3:-"android"}

echo "📋 Thông tin keystore:"
echo "   Path: $KEYSTORE_PATH"
echo "   Alias: $ALIAS"
echo ""

# Kiểm tra file keystore có tồn tại không
if [ ! -f "$KEYSTORE_PATH" ]; then
    echo "❌ Keystore không tồn tại tại: $KEYSTORE_PATH"
    echo ""
    echo "💡 Để tạo debug keystore mới:"
    echo "   keytool -genkey -v -keystore ~/.android/debug.keystore -storepass android -alias androiddebugkey -keypass android -keyalg RSA -keysize 2048 -validity 10000"
    exit 1
fi

echo "🔍 Đang lấy SHA-256 fingerprint..."
echo ""

# Lấy SHA-256 fingerprint
SHA256=$(keytool -list -v -keystore "$KEYSTORE_PATH" -alias "$ALIAS" -storepass "$PASSWORD" -keypass "$PASSWORD" 2>/dev/null | grep "SHA256:" | sed 's/.*SHA256: //')

if [ -z "$SHA256" ]; then
    echo "❌ Không thể lấy SHA-256 fingerprint. Vui lòng kiểm tra lại keystore path, alias và password."
    exit 1
fi

echo "✅ SHA-256 Fingerprint:"
echo "   $SHA256"
echo ""
echo "📝 Các bước tiếp theo:"
echo "   1. Copy SHA-256 fingerprint ở trên"
echo "   2. Mở file assetlinks.json trong project"
echo "   3. Thay thế 'REPLACE_WITH_YOUR_SHA256_FINGERPRINT' bằng fingerprint vừa copy"
echo "   4. Host file assetlinks.json tại:"
echo "      https://pokemonapp.example.com/.well-known/assetlinks.json"
echo ""
echo "   5. Đảm bảo file trả về:"
echo "      - Content-Type: application/json"
echo "      - Status code: 200"
echo "      - Accessible via HTTPS"
echo ""
echo "   6. Test verification:"
echo "      adb shell pm get-app-links com.example.pokemonneeee"
echo ""

