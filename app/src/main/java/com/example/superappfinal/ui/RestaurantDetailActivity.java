package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.TextView; import android.widget.Button; import android.app.DatePickerDialog; import android.app.TimePickerDialog; import android.app.AlarmManager; import android.app.PendingIntent; import android.content.Intent; import android.content.Context; import java.util.Calendar; import android.widget.Toast;
import com.example.superappfinal.R; import com.example.superappfinal.db.AppDatabase; import com.example.superappfinal.db.Restaurant; import com.example.superappfinal.db.Reservation; import com.example.superappfinal.db.User;
public class RestaurantDetailActivity extends Activity {
  TextView tvName, tvAddr; Button btnReserve, btnViewMenu; AppDatabase db; Restaurant r; int rid; String customerEmail;
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_restaurant_detail);
    tvName=findViewById(R.id.tvRName); tvAddr=findViewById(R.id.tvRAddress); btnReserve=findViewById(R.id.btnReserve); btnViewMenu=findViewById(R.id.btnViewMenu);
    db=AppDatabase.getInstance(this); rid=getIntent().getIntExtra("rid", -1); customerEmail=getIntent().getStringExtra("customerEmail"); if (rid!=-1){ r = db.restaurantDao().getAll().stream().filter(x->x.id==rid).findFirst().orElse(null); if (r!=null){ tvName.setText(r.name); tvAddr.setText(r.address);} }
    btnViewMenu.setOnClickListener(v->{ Intent i=new Intent(this, MenuActivity.class); i.putExtra("rid", rid); i.putExtra("customerEmail", customerEmail); startActivity(i); });
    btnReserve.setOnClickListener(v->{ Calendar c=Calendar.getInstance(); new DatePickerDialog(this, (view, year, month, day)->{ String date = year+"-"+(month+1)+"-"+day; new TimePickerDialog(this, (tview,h,m)->{ String time = String.format("%02d:%02d", h, m); // ask lead time via simple dialog (15,30,60,120)
        int lead=60; Reservation res=new Reservation(); res.restaurantId=rid; res.customerEmail = customerEmail==null?"guest@example.com":customerEmail; res.date=date; res.time=time; res.seats=1; res.reminderMinutesBefore=lead; db.reservationDao().insert(res);
        // loyalty points
        User u = db.userDao().findByEmail(res.customerEmail); if (u!=null){ u.loyaltyPoints = (u.loyaltyPoints==0?0:u.loyaltyPoints)+10; db.userDao().insert(u); }
        Toast.makeText(this, "Yay! Your table is waiting. See you soon at " + r.name + "!", Toast.LENGTH_LONG).show();
        // show QR
        Intent iq = new Intent(this, QRActivity.class); iq.putExtra("payload", "res:"+res.id+";r:"+rid+";d:"+date+";t:"+time); startActivity(iq);
      }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show(); }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show(); });
  }
}
