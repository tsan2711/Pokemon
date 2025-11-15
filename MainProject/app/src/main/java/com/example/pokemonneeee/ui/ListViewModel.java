package com.example.pokemonneeee.ui;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import android.app.Application;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import com.example.pokemonneeee.data.PokemonRepository;
import com.example.pokemonneeee.data.db.PokemonEntity;

public class ListViewModel extends ViewModel {
    private PokemonRepository mRepository;
    private final MutableLiveData<List<PokemonEntity>> mAllPokemon;
    private boolean dataInitialized = false;

    public ListViewModel() {
        mAllPokemon = new MutableLiveData<>();
    }

    public LiveData<List<PokemonEntity>> getAllPokemon() {
        return mAllPokemon;
    }

    // Gọi hàm này từ UI để yêu cầu API làm mới dữ liệu
    public void refreshPokemonList() {
        // Chỉ tạo dữ liệu mẫu lần đầu, không reset mỗi lần Fragment onCreate
        if (!dataInitialized) {
            createSampleData();
            dataInitialized = true;
        }
    }
    
    public void updateFavoriteStatus(int id, boolean isFavorite) {
        List<PokemonEntity> current = mAllPokemon.getValue();
        if (current != null) {
            // Update trực tiếp object hiện tại (đã được update trong adapter)
            for (PokemonEntity pokemon : current) {
                if (pokemon.getId() == id) {
                    pokemon.setFavorite(isFavorite);
                    break;
                }
            }
            // Tạo list mới với các object giống nhau để trigger LiveData update
            List<PokemonEntity> updatedList = new ArrayList<>(current);
            // Set lại value để trigger observer và DiffUtil payload
            mAllPokemon.setValue(updatedList);
        }
    }

    private void createSampleData() {
        List<PokemonEntity> samplePokemon = new ArrayList<>();
        
        // 40 Pokemon thần thoại và huyền ảo (Legendary & Mythical)
        samplePokemon.add(new PokemonEntity(144, "Articuno", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/144.png", "Ice", "1.7 m", "55.4 kg", 90, 85, 100, 85));
        samplePokemon.add(new PokemonEntity(145, "Zapdos", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/145.png", "Electric", "1.6 m", "52.6 kg", 90, 90, 85, 100));
        samplePokemon.add(new PokemonEntity(146, "Moltres", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/146.png", "Fire", "2.0 m", "60.0 kg", 90, 100, 90, 90));
        samplePokemon.add(new PokemonEntity(150, "Mewtwo", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/150.png", "Psychic", "2.0 m", "122.0 kg", 106, 110, 90, 130));
        samplePokemon.add(new PokemonEntity(151, "Mew", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/151.png", "Psychic", "0.4 m", "4.0 kg", 100, 100, 100, 100));
        samplePokemon.add(new PokemonEntity(243, "Raikou", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/243.png", "Electric", "1.9 m", "178.0 kg", 90, 85, 75, 115));
        samplePokemon.add(new PokemonEntity(244, "Entei", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/244.png", "Fire", "2.1 m", "198.0 kg", 115, 115, 85, 100));
        samplePokemon.add(new PokemonEntity(245, "Suicune", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/245.png", "Water", "2.0 m", "187.0 kg", 100, 75, 115, 85));
        samplePokemon.add(new PokemonEntity(249, "Lugia", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/249.png", "Psychic", "5.2 m", "216.0 kg", 106, 90, 130, 110));
        samplePokemon.add(new PokemonEntity(250, "Ho-Oh", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/250.png", "Fire", "3.8 m", "199.0 kg", 106, 130, 90, 90));
        samplePokemon.add(new PokemonEntity(251, "Celebi", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/251.png", "Psychic", "0.6 m", "5.0 kg", 100, 100, 100, 100));
        samplePokemon.add(new PokemonEntity(377, "Regirock", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/377.png", "Rock", "1.7 m", "230.0 kg", 80, 100, 200, 50));
        samplePokemon.add(new PokemonEntity(378, "Regice", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/378.png", "Ice", "1.8 m", "175.0 kg", 80, 50, 100, 50));
        samplePokemon.add(new PokemonEntity(379, "Registeel", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/379.png", "Steel", "1.9 m", "205.0 kg", 80, 75, 150, 50));
        samplePokemon.add(new PokemonEntity(380, "Latias", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/380.png", "Dragon", "1.4 m", "40.0 kg", 80, 80, 90, 110));
        samplePokemon.add(new PokemonEntity(381, "Latios", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/381.png", "Dragon", "2.0 m", "60.0 kg", 80, 90, 80, 110));
        samplePokemon.add(new PokemonEntity(382, "Kyogre", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/382.png", "Water", "4.5 m", "352.0 kg", 100, 100, 90, 90));
        samplePokemon.add(new PokemonEntity(383, "Groudon", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/383.png", "Ground", "3.5 m", "950.0 kg", 100, 150, 140, 90));
        samplePokemon.add(new PokemonEntity(384, "Rayquaza", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/384.png", "Dragon", "7.0 m", "206.5 kg", 105, 150, 90, 95));
        samplePokemon.add(new PokemonEntity(385, "Jirachi", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/385.png", "Steel", "0.3 m", "1.1 kg", 100, 100, 100, 100));
        samplePokemon.add(new PokemonEntity(386, "Deoxys", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/386.png", "Psychic", "1.7 m", "60.8 kg", 50, 150, 50, 150));
        samplePokemon.add(new PokemonEntity(480, "Uxie", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/480.png", "Psychic", "0.3 m", "0.3 kg", 75, 75, 130, 95));
        samplePokemon.add(new PokemonEntity(481, "Mesprit", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/481.png", "Psychic", "0.3 m", "0.3 kg", 80, 105, 105, 80));
        samplePokemon.add(new PokemonEntity(482, "Azelf", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/482.png", "Psychic", "0.3 m", "0.3 kg", 75, 125, 70, 115));
        samplePokemon.add(new PokemonEntity(483, "Dialga", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/483.png", "Steel", "5.4 m", "683.0 kg", 100, 120, 120, 90));
        samplePokemon.add(new PokemonEntity(484, "Palkia", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/484.png", "Water", "4.2 m", "336.0 kg", 90, 120, 100, 100));
        samplePokemon.add(new PokemonEntity(485, "Heatran", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/485.png", "Fire", "1.7 m", "430.0 kg", 91, 90, 106, 77));
        samplePokemon.add(new PokemonEntity(486, "Regigigas", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/486.png", "Normal", "3.7 m", "420.0 kg", 110, 160, 110, 100));
        samplePokemon.add(new PokemonEntity(487, "Giratina", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/487.png", "Ghost", "4.5 m", "750.0 kg", 150, 100, 120, 90));
        samplePokemon.add(new PokemonEntity(488, "Cresselia", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/488.png", "Psychic", "1.5 m", "85.6 kg", 120, 70, 120, 85));
        samplePokemon.add(new PokemonEntity(489, "Phione", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/489.png", "Water", "0.4 m", "3.1 kg", 80, 80, 80, 80));
        samplePokemon.add(new PokemonEntity(490, "Manaphy", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/490.png", "Water", "0.3 m", "1.4 kg", 100, 100, 100, 100));
        samplePokemon.add(new PokemonEntity(491, "Darkrai", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/491.png", "Dark", "1.5 m", "50.5 kg", 70, 90, 90, 125));
        samplePokemon.add(new PokemonEntity(492, "Shaymin", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/492.png", "Grass", "0.2 m", "2.1 kg", 100, 100, 100, 100));
        samplePokemon.add(new PokemonEntity(493, "Arceus", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/493.png", "Normal", "3.2 m", "320.0 kg", 120, 120, 120, 120));
        samplePokemon.add(new PokemonEntity(494, "Victini", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/494.png", "Psychic", "0.4 m", "4.0 kg", 100, 100, 100, 100));
        samplePokemon.add(new PokemonEntity(638, "Cobalion", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/638.png", "Steel", "2.1 m", "250.0 kg", 91, 90, 129, 108));
        samplePokemon.add(new PokemonEntity(639, "Terrakion", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/639.png", "Rock", "1.9 m", "260.0 kg", 91, 129, 90, 108));
        samplePokemon.add(new PokemonEntity(640, "Virizion", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/640.png", "Grass", "2.0 m", "200.0 kg", 91, 90, 72, 108));
        samplePokemon.add(new PokemonEntity(641, "Tornadus", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/641.png", "Flying", "1.5 m", "63.0 kg", 79, 115, 70, 111));
        samplePokemon.add(new PokemonEntity(642, "Thundurus", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/642.png", "Electric", "1.5 m", "61.0 kg", 79, 115, 70, 111));
        samplePokemon.add(new PokemonEntity(643, "Reshiram", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/643.png", "Dragon", "3.2 m", "330.0 kg", 100, 120, 100, 90));
        samplePokemon.add(new PokemonEntity(644, "Zekrom", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/644.png", "Dragon", "2.9 m", "345.0 kg", 100, 150, 120, 90));
        samplePokemon.add(new PokemonEntity(645, "Landorus", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/645.png", "Ground", "1.5 m", "68.0 kg", 89, 125, 90, 101));
        
        mAllPokemon.setValue(samplePokemon);
    }
}
