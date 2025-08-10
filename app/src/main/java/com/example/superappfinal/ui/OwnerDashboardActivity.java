package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.Button; import android.content.Intent; import com.example.superappfinal.R;
public class OwnerDashboardActivity extends Activity {
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_owner_dashboard);
    Button bAdd=findViewById(R.id.btnAddRestaurant); Button bMenu=findViewById(R.id.btnManageMenu); Button bRes=findViewById(R.id.btnViewReservations); Button bSet=findViewById(R.id.btnSettings);
    String email=getIntent().getStringExtra("email"); bAdd.setOnClickListener(v->{ Intent i=new Intent(this, AddRestaurantActivity.class); i.putExtra("ownerEmail", email); startActivity(i); });
    bMenu.setOnClickListener(v->{ Intent i=new Intent(this, RestaurantListActivity.class); i.putExtra("mode","owner"); i.putExtra("ownerEmail", email); startActivity(i); });
    bRes.setOnClickListener(v->{ Intent i=new Intent(this, RestaurantListActivity.class); i.putExtra("mode","owner_reservations"); i.putExtra("ownerEmail", email); startActivity(i); });
    bSet.setOnClickListener(v->{ startActivity(new Intent(this, SettingsActivity.class)); });
  }
}
