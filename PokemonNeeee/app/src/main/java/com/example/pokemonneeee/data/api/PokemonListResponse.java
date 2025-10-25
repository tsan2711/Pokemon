package com.example.pokemonneeee.data.api;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PokemonListResponse {
    @SerializedName("results")
    private List<PokemonResult> results;

    // Constructor
    public PokemonListResponse() {}

    public PokemonListResponse(List<PokemonResult> results) {
        this.results = results;
    }

    // Getter
    public List<PokemonResult> getResults() { 
        return results; 
    }

    // Setter
    public void setResults(List<PokemonResult> results) {
        this.results = results;
    }
}
