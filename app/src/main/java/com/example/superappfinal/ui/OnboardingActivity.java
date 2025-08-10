package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.Button; import android.content.Intent; import com.example.superappfinal.R;
public class OnboardingActivity extends Activity {
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_onboarding);
    Button b = findViewById(R.id.btnGetStarted); b.setOnClickListener(v->{ startActivity(new Intent(this, LoginActivity.class)); finish(); });
  }
}
