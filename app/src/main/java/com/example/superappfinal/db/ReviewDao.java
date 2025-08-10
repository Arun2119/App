package com.example.superappfinal.db;
import androidx.room.Dao; import androidx.room.Insert; import androidx.room.Query; import java.util.List;
@Dao public interface ReviewDao {
  @Insert void insert(Review r);
  @Query("SELECT * FROM Review WHERE restaurantId = :rid") List<Review> getForRestaurant(int rid);
}
