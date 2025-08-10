package com.example.superappfinal.db;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class Review {
  @PrimaryKey(autoGenerate = true) public int id;
  public int restaurantId; public String customerEmail; public String text; public int rating;
}
