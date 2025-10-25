package com.example.pokemonneeee.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pokemonneeee.databinding.ItemPokemonStatBinding;
import com.example.pokemonneeee.R;

public class PokemonStatsAdapter extends RecyclerView.Adapter<PokemonStatsAdapter.StatViewHolder> {
    
    private String[] statLabels = {"HP", "Attack", "Defense", "Speed"};
    private int[] statValues = {0, 0, 0, 0};
    private int[] statColors = {
        R.color.pokemon_fire_primary,
        R.color.pokemon_fighting_primary, 
        R.color.pokemon_rock_primary,
        R.color.pokemon_flying_primary
    };
    
    public void updateStats(int hp, int attack, int defense, int speed) {
        statValues[0] = hp;
        statValues[1] = attack;
        statValues[2] = defense;
        statValues[3] = speed;
        notifyDataSetChanged();
    }
    
    @NonNull
    @Override
    public StatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPokemonStatBinding binding = ItemPokemonStatBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false
        );
        return new StatViewHolder(binding);
    }
    
    @Override
    public void onBindViewHolder(@NonNull StatViewHolder holder, int position) {
        holder.bind(statLabels[position], statValues[position], statColors[position]);
    }
    
    @Override
    public int getItemCount() {
        return statLabels.length;
    }
    
    static class StatViewHolder extends RecyclerView.ViewHolder {
        private ItemPokemonStatBinding binding;
        
        public StatViewHolder(@NonNull ItemPokemonStatBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
        
        public void bind(String label, int value, int colorRes) {
            binding.statLabel.setText(label);
            binding.statValue.setText(String.valueOf(value));
            binding.statValue.setTextColor(binding.getRoot().getContext().getColor(colorRes));
        }
    }
}
