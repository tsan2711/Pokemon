package com.example.pokemonneeee.data.api;

import com.google.gson.annotations.SerializedName;

public class PokemonResult {
    @SerializedName("name")
    private String name;

    @SerializedName("url")
    private String url;

    // Constructor
    public PokemonResult() {}

    public PokemonResult(String name, String url) {
        this.name = name;
        this.url = url;
    }

    // Getters
    public String getName() { 
        return name; 
    }
    
    public String getUrl() { 
        return url; 
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
