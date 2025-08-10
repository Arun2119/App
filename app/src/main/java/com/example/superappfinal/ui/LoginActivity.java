package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.Button; import android.widget.EditText; import android.widget.TextView; import android.widget.Toast; import android.content.Intent;
import com.example.superappfinal.R; import com.example.superappfinal.db.AppDatabase; import com.example.superappfinal.db.User;
public class LoginActivity extends Activity {
  EditText etEmail, etPassword; Button btnLogin, btnSignup; TextView tvSwitch; AppDatabase db; boolean ownerMode=false;
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_login);
    etEmail=findViewById(R.id.etEmail); etPassword=findViewById(R.id.etPassword); btnLogin=findViewById(R.id.btnLogin); btnSignup=findViewById(R.id.btnSignup); tvSwitch=findViewById(R.id.tvSwitch);
    db=AppDatabase.getInstance(this);
    // default owner for demo
    if (db.userDao().findByEmail("owner@example.com")==null){ User u=new User(); u.name="Owner"; u.email="owner@example.com"; u.password="owner123"; u.role="owner"; db.userDao().insert(u); }
    tvSwitch.setOnClickListener(v->{ ownerMode = !ownerMode; tvSwitch.setText(ownerMode?"Switch to customer login":"Switch to owner login"); });
    btnSignup.setOnClickListener(v->{ String email=etEmail.getText().toString().trim(); String pass=etPassword.getText().toString().trim(); if (email.isEmpty()||pass.isEmpty()){ Toast.makeText(this, "Please enter email & password", Toast.LENGTH_SHORT).show(); return; } if (db.userDao().findByEmail(email)!=null){ Toast.makeText(this, "Account exists — try logging in", Toast.LENGTH_SHORT).show(); return; } User u=new User(); u.email=email; u.password=pass; u.name=email.split("@")[0]; u.role = ownerMode?"owner":"customer"; u.loyaltyPoints=0; db.userDao().insert(u); Toast.makeText(this, "Signup done — welcome!", Toast.LENGTH_SHORT).show(); });
    btnLogin.setOnClickListener(v->{ String email=etEmail.getText().toString().trim(); String pass=etPassword.getText().toString().trim(); if (email.isEmpty()||pass.isEmpty()){ Toast.makeText(this, "Enter email & password", Toast.LENGTH_SHORT).show(); return; } User u=db.userDao().login(email, pass); if (u==null){ Toast.makeText(this, "Hmm… that didn’t work. Let’s try again!", Toast.LENGTH_SHORT).show(); return; } if ("owner".equals(u.role)){ Intent i=new Intent(this, OwnerDashboardActivity.class); i.putExtra("email", u.email); startActivity(i);} else { Intent i=new Intent(this, CustomerDashboardActivity.class); i.putExtra("email", u.email); startActivity(i);} finish(); });
  }
}
