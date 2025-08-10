package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import androidx.recyclerview.widget.RecyclerView; import androidx.recyclerview.widget.LinearLayoutManager; import android.widget.EditText; import android.widget.Button; import android.content.Intent;
import com.example.superappfinal.R; import com.example.superappfinal.db.AppDatabase; import com.example.superappfinal.db.Restaurant;
import java.util.List; import java.util.ArrayList;
public class RestaurantListActivity extends Activity {
  RecyclerView rv; AppDatabase db; String mode; String ownerEmail; String customerEmail; EditText etSearch; Button btnFilter; List<Restaurant> list; RestaurantAdapter adapter;
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_restaurant_list);
    rv=findViewById(R.id.rvRestaurants); rv.setLayoutManager(new LinearLayoutManager(this)); etSearch=findViewById(R.id.etSearch); btnFilter=findViewById(R.id.btnFilter);
    db=AppDatabase.getInstance(this); mode=getIntent().getStringExtra("mode"); ownerEmail=getIntent().getStringExtra("ownerEmail"); customerEmail=getIntent().getStringExtra("customerEmail");
    if ("owner".equals(mode)) list = db.restaurantDao().getByOwner(ownerEmail); else list = db.restaurantDao().getAll();
    if (list==null) list = new ArrayList<>();
    adapter = new RestaurantAdapter(list, r->{ Intent i=new Intent(this, RestaurantDetailActivity.class); i.putExtra("rid", r.id); i.putExtra("customerEmail", customerEmail); startActivity(i); });
    rv.setAdapter(adapter);
    btnFilter.setOnClickListener(v->{ /* filter dialog placeholder */ });
  }
}
