package com.example.pokemonneeee.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;

import com.example.pokemonneeee.R;
import com.example.pokemonneeee.data.db.PokemonEntity;
// Import ViewBinding class được tự động tạo ra từ item_pokemon.xml
import com.example.pokemonneeee.databinding.ItemPokemonBinding;
import android.content.Context;
import android.content.res.ColorStateList;
import androidx.core.content.ContextCompat;

public class PokemonListAdapter extends ListAdapter<PokemonEntity, PokemonListAdapter.PokemonViewHolder> {

    // Interface để xử lý click
    public interface OnPokemonClickListener {
        void onPokemonClick(PokemonEntity pokemon);
    }
    private final OnPokemonClickListener clickListener;

    // Constructor
    public PokemonListAdapter(@NonNull OnPokemonClickListener listener) {
        super(DIFF_CALLBACK);
        this.clickListener = listener;
    }

    @NonNull
    @Override
    public PokemonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Sử dụng ViewBinding để inflate layout
        ItemPokemonBinding binding = ItemPokemonBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new PokemonViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PokemonViewHolder holder, int position) {
        PokemonEntity current = getItem(position);
        holder.bind(current, clickListener);
        
        // Animate card entry với staggered delay
        holder.itemView.setAlpha(0f);
        holder.itemView.setScaleX(0.8f);
        holder.itemView.setScaleY(0.8f);
        
        holder.itemView.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(300)
            .setStartDelay(position * 50) // Staggered animation
            .setInterpolator(new android.view.animation.OvershootInterpolator(1.2f))
            .start();
    }

    // ViewHolder
    static class PokemonViewHolder extends RecyclerView.ViewHolder {
        private ItemPokemonBinding binding; // Binding tới item_pokemon.xml

        public PokemonViewHolder(@NonNull ItemPokemonBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(PokemonEntity pokemon, OnPokemonClickListener listener) {
            // Đặt tên
            binding.itemPokemonName.setText(pokemon.getName());
            
            // Đặt Pokemon ID với format #XXX
            String pokemonId = String.format("#%03d", pokemon.getId());
            binding.itemPokemonId.setText(pokemonId);

            // Dùng Glide để tải ảnh với circular crop transformation
            Glide.with(itemView.getContext())
                    .load(pokemon.getImageUrl())
                    .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                    .placeholder(R.drawable.ic_pokemon_placeholder) // Placeholder nếu có
                    .error(R.drawable.ic_pokemon_error) // Error image nếu có
                    .into(binding.itemPokemonImage);

            // Set type từ PokemonEntity
            String pokemonType = pokemon.getType() != null ? pokemon.getType() : "Normal";
            binding.itemPokemonTypeBadge.setText(pokemonType);
            
            // Set type-specific colors và styling
            setTypeSpecificStyling(binding, pokemonType);

            // Set click listener với advanced animations
            itemView.setOnClickListener(v -> {
                // Advanced micro-interaction: Press animation với overshoot
                itemView.startAnimation(android.view.animation.AnimationUtils.loadAnimation(
                    itemView.getContext(), R.anim.card_press_advanced));
                
                // Delay để animation hoàn thành trước khi navigate
                itemView.postDelayed(() -> {
                    itemView.startAnimation(android.view.animation.AnimationUtils.loadAnimation(
                        itemView.getContext(), R.anim.card_release_advanced));
                    
                    // Bounce back animation
                    itemView.postDelayed(() -> {
                        itemView.startAnimation(android.view.animation.AnimationUtils.loadAnimation(
                            itemView.getContext(), R.anim.card_bounce_back));
                        listener.onPokemonClick(pokemon);
                    }, 200);
                }, 150);
            });
        }
        
        private void setTypeSpecificStyling(ItemPokemonBinding binding, String pokemonType) {
            Context context = binding.getRoot().getContext();
            
            // Set type-specific colors cho chip và card background
            switch (pokemonType.toLowerCase()) {
                case "fire":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_fire_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_fire_primary)));
                    // Set card background với màu fire nhạt
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_fire_container));
                    break;
                case "water":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_water_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_water_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_water_container));
                    break;
                case "grass":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_grass_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_grass_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_grass_container));
                    break;
                case "electric":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_electric_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_electric_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_electric_container));
                    break;
                case "psychic":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_psychic_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_psychic_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_psychic_container));
                    break;
                case "ice":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_ice_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_ice_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_ice_container));
                    break;
                case "dragon":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_dragon_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_dragon_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_dragon_container));
                    break;
                case "dark":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_dark_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_dark_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_dark_container));
                    break;
                case "fighting":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_fighting_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_fighting_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_fighting_container));
                    break;
                case "poison":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_poison_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_poison_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_poison_container));
                    break;
                case "ground":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_ground_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_ground_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_ground_container));
                    break;
                case "flying":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_flying_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_flying_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_flying_container));
                    break;
                case "bug":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_bug_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_bug_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_bug_container));
                    break;
                case "rock":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_rock_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_rock_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_rock_container));
                    break;
                case "ghost":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_ghost_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_ghost_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_ghost_container));
                    break;
                case "steel":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_steel_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_steel_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_steel_container));
                    break;
                case "fairy":
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_fairy_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_fairy_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_fairy_container));
                    break;
                default: // Normal
                    binding.itemPokemonTypeBadge.setChipBackgroundColor(ContextCompat.getColorStateList(context, R.color.pokemon_normal_container));
                    binding.itemPokemonTypeBadge.setChipStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pokemon_normal_primary)));
                    binding.itemPokemonCard.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pokemon_normal_container));
                    break;
            }
        }
    }

    // DiffUtil giúp RecyclerView biết item nào thay đổi, thêm, xóa
    // một cách hiệu quả.
    private static final DiffUtil.ItemCallback<PokemonEntity> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<PokemonEntity>() {
        @Override
        public boolean areItemsTheSame(@NonNull PokemonEntity oldItem, @NonNull PokemonEntity newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull PokemonEntity oldItem, @NonNull PokemonEntity newItem) {
            return oldItem.getName().equals(newItem.getName()) &&
                   oldItem.getImageUrl().equals(newItem.getImageUrl());
        }
    };
}
