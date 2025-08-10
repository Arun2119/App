package com.example.superappfinal.db;
import androidx.room.Dao; import androidx.room.Insert; import androidx.room.Query; import java.util.List;
@Dao public interface ReservationDao {
  @Insert void insert(Reservation r);
  @Query("SELECT * FROM Reservation WHERE customerEmail = :email") List<Reservation> getByCustomer(String email);
  @Query("SELECT * FROM Reservation WHERE restaurantId = :rid") List<Reservation> getByRestaurant(int rid);
}
