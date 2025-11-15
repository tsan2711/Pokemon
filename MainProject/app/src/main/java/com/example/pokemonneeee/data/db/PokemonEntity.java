package com.example.pokemonneeee.data.db;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "pokemon_table")
public class PokemonEntity {

    @PrimaryKey
    private int id;
    private String name;
    private String imageUrl;
    private String type;
    private String height;
    private String weight;
    private int hp;
    private int attack;
    private int defense;
    private int speed;
    private boolean isFavorite;

    // Constructor (ignored by Room)
    @Ignore
    public PokemonEntity(int id, String name, String imageUrl) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.isFavorite = false;
    }

    // Constructor with all fields
    public PokemonEntity(int id, String name, String imageUrl, String type, String height, String weight, int hp, int attack, int defense, int speed) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.type = type;
        this.height = height;
        this.weight = weight;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.isFavorite = false;
    }

    // Getters
    public int getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public String getImageUrl() { 
        return imageUrl; 
    }
    
    public String getType() { 
        return type; 
    }
    
    public String getHeight() { 
        return height; 
    }
    
    public String getWeight() { 
        return weight; 
    }
    
    public int getHp() { 
        return hp; 
    }
    
    public int getAttack() { 
        return attack; 
    }
    
    public int getDefense() { 
        return defense; 
    }
    
    public int getSpeed() { 
        return speed; 
    }
    
    public boolean isFavorite() { 
        return isFavorite; 
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public void setHeight(String height) {
        this.height = height;
    }
    
    public void setWeight(String weight) {
        this.weight = weight;
    }
    
    public void setHp(int hp) {
        this.hp = hp;
    }
    
    public void setAttack(int attack) {
        this.attack = attack;
    }
    
    public void setDefense(int defense) {
        this.defense = defense;
    }
    
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    
    public void setFavorite(boolean favorite) {
        this.isFavorite = favorite;
    }
}
