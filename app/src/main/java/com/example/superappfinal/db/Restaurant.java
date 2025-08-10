package com.example.superappfinal.db;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class Restaurant {
  @PrimaryKey(autoGenerate = true) public int id;
  public String ownerEmail; public String name; public String address; public int capacity;
  public String photoPaths; public String videoPath; public String contact; public String location; public String offersJson;
}
