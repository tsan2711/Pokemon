package com.example.viewpokemon;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder> {
    
    private List<Pokemon> pokemonList;
    private Context context;
    
    public PokemonAdapter(List<Pokemon> pokemonList, Context context) {
        this.pokemonList = pokemonList;
        this.context = context;
    }
    
    @NonNull
    @Override
    public PokemonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pokemon, parent, false);
        return new PokemonViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull PokemonViewHolder holder, int position) {
        Pokemon pokemon = pokemonList.get(position);
        
        // Set Pokemon name
        holder.pokemonName.setText(pokemon.getName());
        
        // Set Pokemon ID
        holder.pokemonId.setText("ID: #" + String.format("%03d", pokemon.getId()));
        
        // Set Pokemon details (height and weight)
        String height = String.format("%.1f", pokemon.getHeight() / 10.0) + "m";
        String weight = String.format("%.1f", pokemon.getWeight() / 10.0) + "kg";
        holder.pokemonDetails.setText("Height: " + height + " | Weight: " + weight);
        
        // Load Pokemon image using Glide
        if (pokemon.getSprites() != null && pokemon.getSprites().getFrontDefault() != null) {
            Glide.with(context)
                    .load(pokemon.getSprites().getFrontDefault())
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .error(R.drawable.ic_launcher_foreground)
                    .into(holder.pokemonImage);
        }
        
        // Set click listener for View button
        holder.viewButton.setOnClickListener(v -> {
            // Create deep link intent
            String deepLink = "pokemonapp://pokemon/pokemon/" + pokemon.getId();
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(deepLink));
            
            // Debug log
            System.out.println("ViewPokemon - Deep Link: " + deepLink);
            
            // Try to start the activity directly
            try {
                context.startActivity(intent);
                System.out.println("ViewPokemon - Successfully started deep link");
            } catch (Exception e) {
                System.out.println("ViewPokemon - Failed to start deep link: " + e.getMessage());
                
                // Fallback: Try alternative methods
                try {
                    // Method 1: Try with explicit package name
                    Intent explicitIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(deepLink));
                    explicitIntent.setPackage("com.example.pokemonneeee");
                    context.startActivity(explicitIntent);
                    System.out.println("ViewPokemon - Successfully started with explicit package");
                } catch (Exception e2) {
                    System.out.println("ViewPokemon - Failed with explicit package: " + e2.getMessage());
                    
                    // Method 2: Try with different intent flags
                    try {
                        Intent flagIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(deepLink));
                        flagIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(flagIntent);
                        System.out.println("ViewPokemon - Successfully started with flags");
                    } catch (Exception e3) {
                        System.out.println("ViewPokemon - All methods failed: " + e3.getMessage());
                        
                        // Final fallback: show error message
                        android.widget.Toast.makeText(context, 
                            "Cannot open PokemonNeee app. Deep link: " + deepLink, 
                            android.widget.Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return pokemonList.size();
    }
    
    public void updatePokemonList(List<Pokemon> newPokemonList) {
        this.pokemonList = newPokemonList;
        notifyDataSetChanged();
    }
    
    static class PokemonViewHolder extends RecyclerView.ViewHolder {
        ImageView pokemonImage;
        TextView pokemonName;
        TextView pokemonId;
        TextView pokemonDetails;
        Button viewButton;
        
        public PokemonViewHolder(@NonNull View itemView) {
            super(itemView);
            pokemonImage = itemView.findViewById(R.id.pokemonImage);
            pokemonName = itemView.findViewById(R.id.pokemonName);
            pokemonId = itemView.findViewById(R.id.pokemonId);
            pokemonDetails = itemView.findViewById(R.id.pokemonDetails);
            viewButton = itemView.findViewById(R.id.viewButton);
        }
    }
}
