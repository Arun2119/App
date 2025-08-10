package com.example.superappfinal.db;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class Favorite { @PrimaryKey(autoGenerate = true) public int id; public String customerEmail; public int restaurantId; }
