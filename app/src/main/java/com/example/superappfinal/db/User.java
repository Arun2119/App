package com.example.superappfinal.db;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class User {
  @PrimaryKey(autoGenerate = true) public int uid;
  public String name; public String email; public String password; public String role;
  public String bio; public String profileImagePath; public int loyaltyPoints;
}
