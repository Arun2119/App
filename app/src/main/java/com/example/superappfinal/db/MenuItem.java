package com.example.superappfinal.db;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class MenuItem {
  @PrimaryKey(autoGenerate = true) public int id;
  public int restaurantId; public String name; public String description; public double price; public String imagePath; public String category;
}
