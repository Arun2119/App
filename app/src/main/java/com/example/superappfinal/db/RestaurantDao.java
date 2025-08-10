package com.example.superappfinal.db;
import androidx.room.Dao; import androidx.room.Insert; import androidx.room.Query; import java.util.List;
@Dao public interface RestaurantDao {
  @Insert void insert(Restaurant r);
  @Query("SELECT * FROM Restaurant WHERE ownerEmail = :ownerEmail") List<Restaurant> getByOwner(String ownerEmail);
  @Query("SELECT * FROM Restaurant") List<Restaurant> getAll();
  @Query("SELECT * FROM Restaurant WHERE name LIKE '%'||:q||'%' OR address LIKE '%'||:q||'%'") List<Restaurant> search(String q);
}
