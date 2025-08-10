package com.example.superappfinal.db;
import androidx.room.Database; import androidx.room.Room; import androidx.room.RoomDatabase; import android.content.Context;
@Database(entities = {User.class, Restaurant.class, MenuItem.class, Reservation.class, Review.class, Favorite.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
  private static AppDatabase INSTANCE;
  public abstract UserDao userDao(); public abstract RestaurantDao restaurantDao(); public abstract MenuDao menuDao(); public abstract ReservationDao reservationDao(); public abstract ReviewDao reviewDao(); public abstract FavoriteDao favoriteDao();
  public static synchronized AppDatabase getInstance(Context ctx) {
    if (INSTANCE==null) INSTANCE = Room.databaseBuilder(ctx.getApplicationContext(), AppDatabase.class, "superapp_db").allowMainThreadQueries().build();
    return INSTANCE;
  }
}
