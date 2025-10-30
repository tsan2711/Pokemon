package com.example.pokemonneeee.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.pokemonneeee.R;
import com.example.pokemonneeee.databinding.FragmentFavouritesBinding;
import com.example.pokemonneeee.data.db.PokemonEntity;

public class FavouritesFragment extends Fragment {

    private FragmentFavouritesBinding binding;
    private ListViewModel mListViewModel;
    private PokemonListAdapter mAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentFavouritesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize ViewModel - share với ListFragment
        mListViewModel = new ViewModelProvider(requireActivity()).get(ListViewModel.class);

        // Setup RecyclerView
        setupRecyclerView();

        // Observe favorite Pokemon
        mListViewModel.getAllPokemon().observe(getViewLifecycleOwner(), pokemonEntities -> {
            // Filter only favorite Pokemon
            java.util.List<PokemonEntity> favoritePokemon = new java.util.ArrayList<>();
            for (PokemonEntity pokemon : pokemonEntities) {
                if (pokemon.isFavorite()) {
                    favoritePokemon.add(pokemon);
                }
            }
            mAdapter.submitList(favoritePokemon);
            
            // Show/hide empty state
            if (favoritePokemon.isEmpty()) {
                binding.emptyState.setVisibility(View.VISIBLE);
                binding.recyclerView.setVisibility(View.GONE);
            } else {
                binding.emptyState.setVisibility(View.GONE);
                binding.recyclerView.setVisibility(View.VISIBLE);
            }
        });
    }

    private void setupRecyclerView() {
        // Create Adapter and handle Click events
        mAdapter = new PokemonListAdapter(new PokemonListAdapter.OnPokemonClickListener() {
            @Override
            public void onPokemonClick(PokemonEntity pokemon) {
                // Create Bundle for navigation
                Bundle bundle = new Bundle();
                bundle.putInt("pokemonId", pokemon.getId());
                
                // Navigate to DetailFragment
                NavHostFragment.findNavController(FavouritesFragment.this)
                    .navigate(R.id.action_favouritesFragment_to_detailFragment, bundle);
            }
            
            @Override
            public void onFavoriteClick(PokemonEntity pokemon, boolean isFavorite) {
                // Update favorite status in ViewModel
                mListViewModel.updateFavoriteStatus(pokemon.getId(), isFavorite);
            }
        });

        binding.recyclerView.setAdapter(mAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        binding.recyclerView.setLayoutManager(linearLayoutManager);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

