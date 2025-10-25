package com.example.viewpokemon;

import com.google.gson.annotations.SerializedName;

public class Pokemon {
    @SerializedName("id")
    private int id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("sprites")
    private Sprites sprites;
    
    @SerializedName("height")
    private int height;
    
    @SerializedName("weight")
    private int weight;
    
    public Pokemon() {}
    
    public Pokemon(int id, String name, Sprites sprites, int height, int weight) {
        this.id = id;
        this.name = name;
        this.sprites = sprites;
        this.height = height;
        this.weight = weight;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Sprites getSprites() {
        return sprites;
    }
    
    public void setSprites(Sprites sprites) {
        this.sprites = sprites;
    }
    
    public int getHeight() {
        return height;
    }
    
    public void setHeight(int height) {
        this.height = height;
    }
    
    public int getWeight() {
        return weight;
    }
    
    public void setWeight(int weight) {
        this.weight = weight;
    }
    
    public static class Sprites {
        @SerializedName("front_default")
        private String frontDefault;
        
        @SerializedName("front_shiny")
        private String frontShiny;
        
        public Sprites() {}
        
        public Sprites(String frontDefault, String frontShiny) {
            this.frontDefault = frontDefault;
            this.frontShiny = frontShiny;
        }
        
        public String getFrontDefault() {
            return frontDefault;
        }
        
        public void setFrontDefault(String frontDefault) {
            this.frontDefault = frontDefault;
        }
        
        public String getFrontShiny() {
            return frontShiny;
        }
        
        public void setFrontShiny(String frontShiny) {
            this.frontShiny = frontShiny;
        }
    }
}
