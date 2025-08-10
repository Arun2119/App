package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.EditText; import android.widget.Button; import android.widget.Toast; import android.content.Intent; import android.net.Uri;
import com.example.superappfinal.R; import com.example.superappfinal.db.AppDatabase; import com.example.superappfinal.db.MenuItem;
public class AddMenuItemActivity extends Activity {
  EditText etDish, etDesc, etPrice; Button btnPhoto, btnSave; AppDatabase db; int rid; String photo="";
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_add_menu_item);
    etDish=findViewById(R.id.etDish); etDesc=findViewById(R.id.etDesc); etPrice=findViewById(R.id.etPrice); btnPhoto=findViewById(R.id.btnAddPhotoDish); btnSave=findViewById(R.id.btnSaveDish);
    db=AppDatabase.getInstance(this); rid=getIntent().getIntExtra("rid", -1);
    btnPhoto.setOnClickListener(v->{ Intent pick=new Intent(Intent.ACTION_PICK); pick.setType("image/*"); startActivityForResult(pick, 2001); });
    btnSave.setOnClickListener(v->{ String name=etDish.getText().toString().trim(); String desc=etDesc.getText().toString().trim(); double price=0; try{ price=Double.parseDouble(etPrice.getText().toString().trim()); }catch(Exception e){} if (name.isEmpty()){ Toast.makeText(this, "Please enter dish name", Toast.LENGTH_SHORT).show(); return;} MenuItem m=new MenuItem(); m.restaurantId=rid; m.name=name; m.description=desc; m.price=price; m.imagePath=photo; db.menuDao().insert(m); Toast.makeText(this, "Dish saved", Toast.LENGTH_SHORT).show(); finish(); });
  }
  @Override protected void onActivityResult(int req,int res,Intent data){ super.onActivityResult(req,res,data); if (res!=RESULT_OK||data==null) return; if (req==2001){ Uri u=data.getData(); if (u!=null) photo=u.toString(); } }
}
