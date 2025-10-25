#!/bin/bash

echo "Testing Deep Link for PokemonNeee app..."
echo "========================================"

# Test deep link using adb
echo "Testing deep link: pokemonapp://pokemon/pokemon/1"
adb shell am start -W -a android.intent.action.VIEW -d "pokemonapp://pokemon/pokemon/1"

echo ""
echo "Testing deep link: pokemonapp://pokemon/pokemon/25"
adb shell am start -W -a android.intent.action.VIEW -d "pokemonapp://pokemon/pokemon/25"

echo ""
echo "Testing deep link: pokemonapp://pokemon/pokemon/150"
adb shell am start -W -a android.intent.action.VIEW -d "pokemonapp://pokemon/pokemon/150"

echo ""
echo "Deep link tests completed!"
echo "Check the device to see if PokemonNeee app opens correctly."
