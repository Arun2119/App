package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import androidx.recyclerview.widget.RecyclerView; import androidx.recyclerview.widget.LinearLayoutManager; import android.content.Intent;
import com.example.superappfinal.R; import com.example.superappfinal.db.AppDatabase; import com.example.superappfinal.db.MenuItem;
import java.util.List;
public class MenuActivity extends Activity {
  RecyclerView rv; AppDatabase db; int rid; String customerEmail;
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_menu); rv=findViewById(R.id.rvMenu); rv.setLayoutManager(new LinearLayoutManager(this));
    db=AppDatabase.getInstance(this); rid=getIntent().getIntExtra("rid", -1); customerEmail=getIntent().getStringExtra("customerEmail");
    List<MenuItem> list = db.menuDao().getForRestaurant(rid);
    // TODO: adapter to show items and allow selection for pre-order (left as exercise)
  }
}
