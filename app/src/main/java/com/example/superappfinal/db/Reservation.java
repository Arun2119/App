package com.example.superappfinal.db;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class Reservation {
  @PrimaryKey(autoGenerate = true) public int id;
  public int restaurantId; public String customerEmail; public String date; public String time; public int seats;
  public String orderJson; public int reminderMinutesBefore;
}
