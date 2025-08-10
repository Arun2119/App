package com.example.superappfinal.db;
import androidx.room.Dao; import androidx.room.Insert; import androidx.room.Query; import java.util.List;
@Dao public interface MenuDao {
  @Insert void insert(MenuItem m);
  @Query("SELECT * FROM MenuItem WHERE restaurantId = :rid") List<MenuItem> getForRestaurant(int rid);
}
