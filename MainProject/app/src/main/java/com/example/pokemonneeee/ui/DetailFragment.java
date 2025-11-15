package com.example.pokemonneeee.ui;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

// Import...
import com.example.pokemonneeee.databinding.FragmentDetailBinding;
import com.example.pokemonneeee.R;
import com.example.pokemonneeee.data.db.PokemonEntity;
import com.example.pokemonneeee.ui.ListViewModel;
import com.example.pokemonneeee.utils.PokemonTypeUtils;
import android.content.res.ColorStateList;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;

public class DetailFragment extends Fragment {

    private FragmentDetailBinding binding;
    private DetailViewModel mDetailViewModel;
    private ListViewModel mListViewModel;
    private int pokemonId;
    private PokemonStatsAdapter statsAdapter;
    private PokemonEntity currentPokemon;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Lấy ID từ Bundle arguments
        if (getArguments() != null) {
            pokemonId = getArguments().getInt("pokemonId", 1); // Default to 1 if not found
            System.out.println("DetailFragment Debug - Received Pokemon ID: " + pokemonId);
        } else {
            pokemonId = 1; // Default Pokemon ID
            System.out.println("DetailFragment Debug - No arguments, using default Pokemon ID: " + pokemonId);
        }

        // 2. Khởi tạo ViewModels
        mDetailViewModel = new DetailViewModel();
        mListViewModel = new ViewModelProvider(requireActivity()).get(ListViewModel.class);
        
        // 3. Khởi tạo Stats Adapter
        statsAdapter = new PokemonStatsAdapter();
        binding.statsRecyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        binding.statsRecyclerView.setAdapter(statsAdapter);

        // 4. Lấy và "quan sát" Pokémon
 mDetailViewModel.getPokemonById(pokemonId).observe(getViewLifecycleOwner(), pokemonEntity -> {
            if (pokemonEntity != null) {
                currentPokemon = pokemonEntity;
                updatePokemonUI(pokemonEntity);
                updateFavoriteButton(pokemonEntity.isFavorite());
            }
        });

        // 5. Observe ListViewModel để sync favorite status
        mListViewModel.getAllPokemon().observe(getViewLifecycleOwner(), pokemonList -> {
            if (pokemonList != null && currentPokemon != null) {
                // Find matching pokemon in the list
                for (PokemonEntity pokemon : pokemonList) {
                    if (pokemon.getId() == currentPokemon.getId()) {
                        currentPokemon.setFavorite(pokemon.isFavorite());
                        updateFavoriteButton(pokemon.isFavorite());
                        break;
                    }
                }
            }
        });

        // 6. Setup Buttons
        setupButtons();
    }

    private void updatePokemonUI(PokemonEntity pokemon) {
        // Update basic info
        binding.pokemonName.setText(pokemon.getName());
        String pokemonIdText = String.format("#%03d", pokemon.getId());
        binding.pokemonId.setText(pokemonIdText);

        // Load image with custom zoom transformation to focus on Pokemon
        Glide.with(this)
                .load(pokemon.getImageUrl())
                .transform(new com.example.pokemonneeee.utils.PokemonZoomTransformation(1.25f), 
                          new com.bumptech.glide.load.resource.bitmap.RoundedCorners(16))
                .into(new com.bumptech.glide.request.target.CustomTarget<android.graphics.drawable.Drawable>() {
                    @Override
                    public void onResourceReady(@NonNull android.graphics.drawable.Drawable resource, @Nullable com.bumptech.glide.request.transition.Transition<? super android.graphics.drawable.Drawable> transition) {
                        binding.pokemonImage.setImageDrawable(resource);
                        
                        // Apply type-based colors instead of dominant color
                        applyTypeBasedColors(pokemon.getType());
                        
                        // Start content animations after image loads
                        startContentAnimations();
                    }

                    @Override
                    public void onLoadCleared(@Nullable android.graphics.drawable.Drawable placeholder) {
                        // Handle cleanup if needed
                    }
                });

        // Update Pokemon info chips với dữ liệu thực từ PokemonEntity
        binding.pokemonTypeChip.setText(pokemon.getType());
        binding.pokemonHeightChip.setText(pokemon.getHeight());
        binding.pokemonWeightChip.setText(pokemon.getWeight());
        
        // Update stats RecyclerView
        statsAdapter.updateStats(
            pokemon.getHp() > 0 ? pokemon.getHp() : 50,
            pokemon.getAttack() > 0 ? pokemon.getAttack() : 50,
            pokemon.getDefense() > 0 ? pokemon.getDefense() : 50,
            pokemon.getSpeed() > 0 ? pokemon.getSpeed() : 50
        );
        
        // Apply type color to type chip background
        int typeColor = PokemonTypeUtils.getTypeColor(requireContext(), pokemon.getType());
        binding.pokemonTypeChip.setBackgroundColor(typeColor);
    }

    private void startContentAnimations() {
        // Animate Pokemon name và ID với advanced animation
        binding.pokemonName.setAlpha(0f);
        binding.pokemonName.setTranslationY(50f);
        binding.pokemonName.setScaleX(0.8f);
        binding.pokemonName.setScaleY(0.8f);
        
        binding.pokemonName.animate()
            .alpha(1f)
            .translationY(0f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(400)
            .setInterpolator(new android.view.animation.OvershootInterpolator(1.1f))
            .start();
        
        binding.pokemonId.setAlpha(0f);
        binding.pokemonId.setTranslationY(30f);
        
        binding.pokemonId.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(300)
            .setStartDelay(100)
            .setInterpolator(new android.view.animation.DecelerateInterpolator())
            .start();
        
        // Animate info chips với staggered timing
        animateChip(binding.pokemonTypeChip, 200);
        animateChip(binding.pokemonHeightChip, 300);
        animateChip(binding.pokemonWeightChip, 400);
    }
    
    private void animateChip(android.widget.TextView chip, int delay) {
        chip.setAlpha(0f);
        chip.setTranslationY(40f);
        chip.setScaleX(0.7f);
        chip.setScaleY(0.7f);
        
        chip.animate()
            .alpha(1f)
            .translationY(0f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(350)
            .setStartDelay(delay)
            .setInterpolator(new android.view.animation.OvershootInterpolator(1.3f))
            .start();
    }


    private void applyTypeBasedColors(String pokemonType) {
        // Get type color from PokemonTypeUtils
        int typeColor = PokemonTypeUtils.getTypeColor(requireContext(), pokemonType);
        
        // Apply type color to app bar background với animation
        binding.appBarLayout.setBackgroundColor(Color.argb(0, 
            Color.red(typeColor), 
            Color.green(typeColor), 
            Color.blue(typeColor)));
        
        // Animate background color change
        binding.appBarLayout.animate()
            .setDuration(800)
            .setInterpolator(new android.view.animation.DecelerateInterpolator())
            .withEndAction(() -> {
                // Apply type color with transparency
                binding.appBarLayout.setBackgroundColor(Color.argb(50, 
                    Color.red(typeColor), 
                    Color.green(typeColor), 
                    Color.blue(typeColor)));
            })
            .start();
    }

    private void setupButtons() {
        // FAB Settings button với slide up transition
        binding.fabSettings.setOnClickListener(v -> {
            // Tạo slide up transition cho Settings
            Bundle bundle = new Bundle();
            androidx.core.app.ActivityOptionsCompat options = androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(
                requireContext(),
                R.anim.slide_up_enter,
                R.anim.slide_down_exit
            );
            
            NavHostFragment.findNavController(DetailFragment.this)
                    .navigate(R.id.action_detailFragment_to_settingFragment, bundle);
        });

        // Back button - Quay về MainActivity
        binding.backButton.setOnClickListener(v -> {
            // Quay về fragment trước đó hoặc MainActivity
            NavHostFragment.findNavController(DetailFragment.this).navigateUp();
        });

        // Share button
        binding.shareButton.setOnClickListener(v -> {
            sharePokemon();
        });

        // Favorite button - Toggle favorite status
        binding.favoriteButton.setOnClickListener(v -> {
            if (currentPokemon != null) {
                boolean newFavoriteStatus = !currentPokemon.isFavorite();
                // Update in ListViewModel
                mListViewModel.updateFavoriteStatus(currentPokemon.getId(), newFavoriteStatus);
                // Update local pokemon
                currentPokemon.setFavorite(newFavoriteStatus);
                // Update button icon
                updateFavoriteButton(newFavoriteStatus);
            }
        });
    }
    
    private void updateFavoriteButton(boolean isFavorite) {
        if (isFavorite) {
            binding.favoriteButton.setIcon(ContextCompat.getDrawable(requireContext(), R.drawable.ic_favorite));
            binding.favoriteButton.setIconTint(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), android.R.color.holo_red_dark)));
            binding.favoriteButton.setText("Favorited");
        } else {
            binding.favoriteButton.setIcon(ContextCompat.getDrawable(requireContext(), R.drawable.ic_favorite_border));
            binding.favoriteButton.setIconTint(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.pokemon_normal_primary)));
            binding.favoriteButton.setText("Favorite");
        }
    }

    private void openDeepLink() {
        String deepLinkUrl = "pokemonapp://pokemon/pokemon/" + pokemonId;
        
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(deepLinkUrl));
        
        // Kiểm tra xem có app nào có thể xử lý deep link này không
        if (intent.resolveActivity(requireContext().getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // Fallback: Copy deep link vào clipboard
            android.content.ClipboardManager clipboard = (android.content.ClipboardManager) 
                requireContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
            android.content.ClipData clip = android.content.ClipData.newPlainText("Deep Link", deepLinkUrl);
            clipboard.setPrimaryClip(clip);
            
            // Hiển thị thông báo
            Toast.makeText(requireContext(), "Deep link copied to clipboard: " + deepLinkUrl, Toast.LENGTH_LONG).show();
        }
    }

    private void sharePokemon() {
        PokemonEntity pokemon = mDetailViewModel.getPokemonById(pokemonId).getValue();
        if (pokemon != null) {
            String shareText = String.format(
                "Check out this amazing Pokemon!\n\n" +
                "Name: %s\n" +
                "Type: %s\n" +
                "Height: %s\n" +
                "Weight: %s\n" +
                "ID: #%03d\n\n" +
                "View more details: pokemonapp://pokemon/pokemon/%d",
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getHeight(),
                pokemon.getWeight(),
                pokemon.getId(),
                pokemon.getId()
            );
            
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Pokemon: " + pokemon.getName());
            
            startActivity(Intent.createChooser(shareIntent, "Share Pokemon"));
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
