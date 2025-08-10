package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.Switch; import android.content.SharedPreferences;
import com.example.superappfinal.R;
public class SettingsActivity extends Activity {
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_settings);
    Switch sw=findViewById(R.id.switchDark); SharedPreferences prefs=getSharedPreferences("superapp_prefs", MODE_PRIVATE); boolean dark=prefs.getBoolean("dark_mode", false); sw.setChecked(dark);
    sw.setOnCheckedChangeListener((buttonView, isChecked)->{ prefs.edit().putBoolean("dark_mode", isChecked).apply(); finish(); });
  }
}
