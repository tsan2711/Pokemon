package com.example.pokemonneeee.data;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.LiveData;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// Import các class bạn đã tạo ở Giai đoạn 2
import com.example.pokemonneeee.data.api.ApiService;
import com.example.pokemonneeee.data.api.PokemonListResponse;
import com.example.pokemonneeee.data.api.PokemonResult;
import com.example.pokemonneeee.data.api.RetrofitInstance;
import com.example.pokemonneeee.data.db.AppDatabase;
import com.example.pokemonneeee.data.db.PokemonDao;
import com.example.pokemonneeee.data.db.PokemonEntity;

public class PokemonRepository {

    private static final String TAG = "PokemonRepository";

    private PokemonDao mPokemonDao;
    private ApiService mApiService;
    private LiveData<List<PokemonEntity>> mAllPokemon;
    private Executor mExecutor = Executors.newSingleThreadExecutor(); // Để chạy database ở luồng nền

    // Constructor
    public PokemonRepository(Application application) {
        // Khởi tạo DAO và ApiService
        AppDatabase db = AppDatabase.getDatabase(application);
        mPokemonDao = db.pokemonDao();
        mApiService = RetrofitInstance.getApiService();

        // Lấy LiveData trực tiếp từ DAO.
        // Đây là "nguồn chân lý" (Source of Truth).
        mAllPokemon = mPokemonDao.getAllPokemon();
    }

    /**
     * Hàm này trả về LiveData được "theo dõi" (observed) bởi ViewModel.
     * Dữ liệu này luôn đến từ Room database.
     */
    public LiveData<List<PokemonEntity>> getAllPokemon() {
        return mAllPokemon;
    }

    /**
     * Hàm này trả về LiveData cho CHỈ MỘT Pokémon, lấy từ Room.
     */
    public LiveData<PokemonEntity> getPokemonById(int id) {
        return mPokemonDao.getPokemonById(id);
    }

    /**
     * Hàm này chủ động gọi API để làm mới dữ liệu.
     * Khi có dữ liệu mới, nó sẽ LƯU vào Room.
     * Vì mAllPokemon đang "theo dõi" Room, UI sẽ tự động cập nhật.
     */
    public void refreshPokemonList() {
        // Giới hạn 151 Pokémon (thế hệ 1)
        mApiService.getPokemonList(151).enqueue(new Callback<PokemonListResponse>() {
            @Override
            public void onResponse(Call<PokemonListResponse> call, Response<PokemonListResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d(TAG, "API call successful. Mapping data...");
                    // Chạy việc xử lý data và lưu vào DB trên luồng nền
                    mExecutor.execute(() -> {
                        List<PokemonEntity> networkPokemonList = mapResponseToEntities(response.body());
                        mPokemonDao.insertAll(networkPokemonList);
                    });
                } else {
                    Log.e(TAG, "API call failed. Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<PokemonListResponse> call, Throwable t) {
                // Nếu gọi API thất bại (ví dụ: mất mạng)
                // Không sao cả, app sẽ vẫn hiển thị dữ liệu cũ trong Room.
                Log.e(TAG, "API call failed. Error: " + t.getMessage());
            }
        });
    }

    /**
     * Hàm helper để "biến đổi" dữ liệu từ API (PokemonResult)
     * thành dữ liệu của Database (PokemonEntity).
     */
    private List<PokemonEntity> mapResponseToEntities(PokemonListResponse response) {
        List<PokemonEntity> entityList = new ArrayList<>();
        for (PokemonResult result : response.getResults()) {
            int id = extractIdFromUrl(result.getUrl());
            String imageUrl = getPokemonImageUrl(id);
            String name = capitalizeFirstLetter(result.getName()); // Viết hoa chữ cái đầu

            entityList.add(new PokemonEntity(id, name, imageUrl));
        }
        return entityList;
    }

    /**
     * Helper: Lấy ID từ URL.
     * Ví dụ: "https://pokeapi.co/api/v2/pokemon/25/" -> 25
     */
    private int extractIdFromUrl(String url) {
        // "https://pokeapi.co/api/v2/pokemon/25/"
        // Bỏ dấu "/" cuối cùng
        String[] parts = url.substring(0, url.length() - 1).split("/");
        return Integer.parseInt(parts[parts.length - 1]);
    }

    /**
     * Helper: Lấy link ảnh "official-artwork" dựa theo ID.
     */
    private String getPokemonImageUrl(int id) {
        return "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/" + id + ".png";
    }

    /**
     * Helper: Viết hoa chữ cái đầu (ví dụ: "pikachu" -> "Pikachu")
     */
    private String capitalizeFirstLetter(String original) {
        if (original == null || original.isEmpty()) {
            return original;
        }
        return original.substring(0, 1).toUpperCase() + original.substring(1);
    }
    
    /**
     * Update favorite status for a Pokemon
     */
    public void updateFavoriteStatus(int id, boolean isFavorite) {
        mExecutor.execute(() -> {
            mPokemonDao.updateFavoriteStatus(id, isFavorite);
        });
    }
    
    /**
     * Get all favorite Pokemon
     */
    public LiveData<List<PokemonEntity>> getFavoritePokemon() {
        return mPokemonDao.getFavoritePokemon();
    }
}
