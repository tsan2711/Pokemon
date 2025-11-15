package com.example.pokemonneeee.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.pokemonneeee.R;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;

// Import các class ViewBinding, SafeArgs, ViewModel...
import com.example.pokemonneeee.databinding.FragmentListBinding;
import com.example.pokemonneeee.data.db.PokemonEntity;
import com.example.pokemonneeee.ui.ListViewModel;

public class ListFragment extends Fragment {

    private FragmentListBinding binding; // ViewBinding cho fragment_list.xml
    private ListViewModel mListViewModel;
    private PokemonListAdapter mAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Sử dụng ViewBinding
        binding = FragmentListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Khởi tạo ViewModel với ViewModelProvider để share data
        mListViewModel = new ViewModelProvider(requireActivity()).get(ListViewModel.class);

        // 2. Setup RecyclerView
        setupRecyclerView();

        // 3. "Quan sát" (Observe) LiveData
        mListViewModel.getAllPokemon().observe(getViewLifecycleOwner(), pokemonEntities -> {
            // Khi data thay đổi (từ API hoặc Room), submit cho adapter
            mAdapter.submitList(pokemonEntities);
        });

        // 4. Yêu cầu làm mới dữ liệu từ API
        // (Chỉ gọi 1 lần khi Fragment được tạo)
        mListViewModel.refreshPokemonList();
    }

    private void setupRecyclerView() {
        // Tạo Adapter và truyền vào xử lý Click
        mAdapter = new PokemonListAdapter(new PokemonListAdapter.OnPokemonClickListener() {
            @Override
            public void onPokemonClick(PokemonEntity pokemon) {
                // Tạo Bundle cho navigation
                Bundle bundle = new Bundle();
                bundle.putInt("pokemonId", pokemon.getId());
                
                // Navigate đến DetailFragment
                NavHostFragment.findNavController(ListFragment.this)
                    .navigate(R.id.action_listFragment_to_detailFragment, bundle);
            }
            
            @Override
            public void onFavoriteClick(PokemonEntity pokemon, boolean isFavorite) {
                // Update favorite status in ViewModel
                mListViewModel.updateFavoriteStatus(pokemon.getId(), isFavorite);
            }
        });

        binding.recyclerView.setAdapter(mAdapter);
        // Sử dụng LinearLayoutManager để hiển thị 1 item mỗi row
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        binding.recyclerView.setLayoutManager(linearLayoutManager);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Tránh memory leak
    }
}
