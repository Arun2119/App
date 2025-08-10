package com.example.superappfinal.db;
import androidx.room.Dao; import androidx.room.Insert; import androidx.room.Query; import java.util.List;
@Dao public interface FavoriteDao {
  @Insert void insert(Favorite f);
  @Query("SELECT * FROM Favorite WHERE customerEmail = :email") List<Favorite> getByCustomer(String email);
  @Query("DELETE FROM Favorite WHERE customerEmail = :email AND restaurantId = :rid") void remove(String email, int rid);
}
