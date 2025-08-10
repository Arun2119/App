package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.content.Intent; import android.os.Handler; import com.example.superappfinal.R;
public class SplashActivity extends Activity {
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_splash);
    new Handler().postDelayed(() -> { startActivity(new Intent(this, OnboardingActivity.class)); finish(); }, 900);
  }
}
