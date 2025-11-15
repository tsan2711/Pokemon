#!/bin/bash

# Script để chạy local server cho WebPokemon
# Sử dụng: ./start_server.sh [port]

PORT=${1:-8000}

echo "🚀 Starting local server for WebPokemon..."
echo "📁 Directory: $(pwd)"
echo "🌐 Port: $PORT"
echo ""
echo "📱 To access from Android emulator:"
echo "   http://10.0.2.2:$PORT"
echo ""
echo "💻 To access from local machine:"
echo "   http://localhost:$PORT"
echo ""
echo "Press Ctrl+C to stop the server"
echo ""

# Kiểm tra Python version
if command -v python3 &> /dev/null; then
    echo "✅ Using Python 3"
    python3 -m http.server $PORT
elif command -v python &> /dev/null; then
    echo "✅ Using Python"
    python -m http.server $PORT
elif command -v php &> /dev/null; then
    echo "✅ Using PHP"
    php -S localhost:$PORT
else
    echo "❌ Error: Python or PHP not found"
    echo "Please install Python 3 or PHP to run the server"
    exit 1
fi

