package com.example.pokemonneeee.utils;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.example.pokemonneeee.R;

public class PokemonTypeUtils {
    
    public static class TypeInfo {
        public int colorRes;
        public int iconRes;
        
        public TypeInfo(int colorRes, int iconRes) {
            this.colorRes = colorRes;
            this.iconRes = iconRes;
        }
    }
    
    public static TypeInfo getTypeInfo(String type) {
        if (type == null) {
            return getTypeInfo("Normal");
        }
        
        switch (type.toLowerCase()) {
            case "fire":
                return new TypeInfo(R.color.type_fire, R.drawable.ic_type_fire);
            case "water":
                return new TypeInfo(R.color.type_water, R.drawable.ic_type_water);
            case "grass":
                return new TypeInfo(R.color.type_grass, R.drawable.ic_type_grass);
            case "electric":
                return new TypeInfo(R.color.type_electric, R.drawable.ic_type_electric);
            case "psychic":
                return new TypeInfo(R.color.type_psychic, R.drawable.ic_type_psychic);
            case "ice":
                return new TypeInfo(R.color.type_ice, R.drawable.ic_type_ice);
            case "dragon":
                return new TypeInfo(R.color.type_dragon, R.drawable.ic_type_dragon);
            case "dark":
                return new TypeInfo(R.color.type_dark, R.drawable.ic_type_dark);
            case "fighting":
                return new TypeInfo(R.color.type_fighting, R.drawable.ic_type_fighting);
            case "poison":
                return new TypeInfo(R.color.type_poison, R.drawable.ic_type_poison);
            case "ground":
                return new TypeInfo(R.color.type_ground, R.drawable.ic_type_ground);
            case "flying":
                return new TypeInfo(R.color.type_flying, R.drawable.ic_type_flying);
            case "bug":
                return new TypeInfo(R.color.type_bug, R.drawable.ic_type_bug);
            case "rock":
                return new TypeInfo(R.color.type_rock, R.drawable.ic_type_rock);
            case "ghost":
                return new TypeInfo(R.color.type_ghost, R.drawable.ic_type_ghost);
            case "steel":
                return new TypeInfo(R.color.type_steel, R.drawable.ic_type_steel);
            case "fairy":
                return new TypeInfo(R.color.type_fairy, R.drawable.ic_type_fairy);
            case "normal":
            default:
                return new TypeInfo(R.color.type_normal, R.drawable.ic_type_normal);
        }
    }
    
    public static int getTypeColor(Context context, String type) {
        TypeInfo typeInfo = getTypeInfo(type);
        return ContextCompat.getColor(context, typeInfo.colorRes);
    }
    
    public static int getTypeIcon(String type) {
        TypeInfo typeInfo = getTypeInfo(type);
        return typeInfo.iconRes;
    }
}
