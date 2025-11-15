package com.example.pokemonneeee.data.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    // https://pokeapi.co/api/v2/pokemon?limit=151
    @GET("pokemon")
    Call<PokemonListResponse> getPokemonList(@Query("limit") int limit);

    // https://pokeapi.co/api/v2/pokemon/{id}
    // (Sẽ dùng cho màn hình Detail sau)
    // @GET("pokemon/{id}")
    // Call<PokemonDetail> getPokemonDetail(@Path("id") int id);
}
