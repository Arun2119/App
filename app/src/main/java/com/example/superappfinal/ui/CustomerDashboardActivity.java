package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.Button; import android.content.Intent; import com.example.superappfinal.R;
public class CustomerDashboardActivity extends Activity {
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_customer_dashboard);
    Button bBrowse=findViewById(R.id.btnBrowse); Button bFav=findViewById(R.id.btnFavorites); Button bRes=findViewById(R.id.btnMyReservations); Button bSet=findViewById(R.id.btnSettingsCustomer);
    String email = getIntent().getStringExtra("email"); bBrowse.setOnClickListener(v->{ Intent i=new Intent(this, RestaurantListActivity.class); i.putExtra("mode","all"); i.putExtra("customerEmail", email); startActivity(i); });
    bFav.setOnClickListener(v->{ /* favorites screen placeholder */ });
    bRes.setOnClickListener(v->{ /* my reservations placeholder */ });
    bSet.setOnClickListener(v->{ startActivity(new Intent(this, SettingsActivity.class)); });
  }
}
