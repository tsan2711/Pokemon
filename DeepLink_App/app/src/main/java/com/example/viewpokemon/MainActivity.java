package com.example.viewpokemon;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private RecyclerView pokemonRecyclerView;
    private ProgressBar progressBar;
    private PokemonAdapter pokemonAdapter;
    private List<Pokemon> pokemonList;
    private PokemonApiService apiService;
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupRecyclerView();
        setupApiService();
        loadPokemonData();
    }

    private void initViews() {
        pokemonRecyclerView = findViewById(R.id.pokemonRecyclerView);
        progressBar = findViewById(R.id.progressBar);
        pokemonList = new ArrayList<>();
        executorService = Executors.newFixedThreadPool(5);
    }

    private void setupRecyclerView() {
        pokemonAdapter = new PokemonAdapter(pokemonList, this);
        pokemonRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        pokemonRecyclerView.setAdapter(pokemonAdapter);
    }

    private void setupApiService() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://pokeapi.co/api/v2/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        
        apiService = retrofit.create(PokemonApiService.class);
    }

    private void loadPokemonData() {
        showProgressBar(true);
        
        // Load 40 Legendary/Mythical Pokemon IDs
        int[] legendaryPokemonIds = {
            144, 145, 146, 150, 151,  // Gen I
            243, 244, 245, 249, 250, 251,  // Gen II
            377, 378, 379, 380, 381, 382, 383, 384, 385, 386,  // Gen III
            480, 481, 482, 483, 484, 485, 486, 487, 488, 489, 490, 491, 492, 493, 494,  // Gen IV
            638, 639, 640, 641, 642, 643, 644, 645  // Gen V
        };
        
        for (int pokemonId : legendaryPokemonIds) {
            final int currentId = pokemonId;
            executorService.execute(() -> {
                Call<Pokemon> call = apiService.getPokemon(currentId);
                call.enqueue(new Callback<Pokemon>() {
                    @Override
                    public void onResponse(Call<Pokemon> call, Response<Pokemon> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            runOnUiThread(() -> {
                                pokemonList.add(response.body());
                                pokemonAdapter.notifyItemInserted(pokemonList.size() - 1);
                                
                                // Hide progress bar when all Pokemon are loaded
                                if (pokemonList.size() == legendaryPokemonIds.length) {
                                    showProgressBar(false);
                                }
                            });
                        } else {
                            runOnUiThread(() -> {
                                Toast.makeText(MainActivity.this, 
                                    "Failed to load Pokemon #" + currentId, 
                                    Toast.LENGTH_SHORT).show();
                            });
                        }
                    }

                    @Override
                    public void onFailure(Call<Pokemon> call, Throwable t) {
                        runOnUiThread(() -> {
                            Toast.makeText(MainActivity.this, 
                                "Network error: " + t.getMessage(), 
                                Toast.LENGTH_SHORT).show();
                        });
                    }
                });
            });
        }
    }

    private void showProgressBar(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdown();
        }
    }
}