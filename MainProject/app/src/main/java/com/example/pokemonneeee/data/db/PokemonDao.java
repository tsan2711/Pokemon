package com.example.pokemonneeee.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface PokemonDao {

    // Nếu có Pokémon mới trùng ID, nó sẽ bị ghi đè
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<PokemonEntity> pokemonList);

    // Trả về LiveData, UI sẽ tự cập nhật khi data thay đổi
    @Query("SELECT * FROM pokemon_table")
    LiveData<List<PokemonEntity>> getAllPokemon();

    // Lấy một Pokemon theo ID
    @Query("SELECT * FROM pokemon_table WHERE id = :id")
    LiveData<PokemonEntity> getPokemonById(int id);

    // Thêm method để insert một Pokemon đơn lẻ
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(PokemonEntity pokemon);

    // Thêm method để xóa tất cả Pokemon
    @Query("DELETE FROM pokemon_table")
    void deleteAll();
    
    // Update favorite status
    @Query("UPDATE pokemon_table SET isFavorite = :isFavorite WHERE id = :id")
    void updateFavoriteStatus(int id, boolean isFavorite);
    
    // Get all favorite Pokemon
    @Query("SELECT * FROM pokemon_table WHERE isFavorite = 1")
    LiveData<List<PokemonEntity>> getFavoritePokemon();
}
