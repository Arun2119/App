package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.Button; import android.widget.EditText; import android.widget.Toast; import android.content.Intent; import android.net.Uri;
import com.example.superappfinal.R; import com.example.superappfinal.db.AppDatabase; import com.example.superappfinal.db.Restaurant;
public class AddRestaurantActivity extends Activity {
  EditText etName, etAddress, etCapacity; Button btnPhotos, btnVideo, btnSave; AppDatabase db; String ownerEmail; String photos=""; String video="";
  @Override protected void onCreate(Bundle s){ super.onCreate(s); setContentView(R.layout.activity_add_restaurant);
    etName=findViewById(R.id.etName); etAddress=findViewById(R.id.etAddress); etCapacity=findViewById(R.id.etCapacity);
    btnPhotos=findViewById(R.id.btnAddPhotos); btnVideo=findViewById(R.id.btnAddVideo); btnSave=findViewById(R.id.btnSave);
    db=AppDatabase.getInstance(this); ownerEmail=getIntent().getStringExtra("ownerEmail");
    btnPhotos.setOnClickListener(v->{ Intent pick = new Intent(Intent.ACTION_PICK); pick.setType("image/*"); pick.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true); startActivityForResult(pick, 1001); });
    btnVideo.setOnClickListener(v->{ Intent pick = new Intent(Intent.ACTION_PICK); pick.setType("video/*"); startActivityForResult(pick, 1002); });
    btnSave.setOnClickListener(v->{ String name=etName.getText().toString().trim(); String addr=etAddress.getText().toString().trim(); int cap=0; try{cap=Integer.parseInt(etCapacity.getText().toString().trim());}catch(Exception e){} if(name.isEmpty()||addr.isEmpty()||cap<=0){ Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show(); return;} Restaurant r=new Restaurant(); r.name=name; r.address=addr; r.capacity=cap; r.ownerEmail=ownerEmail; r.photoPaths=photos; r.videoPath=video; db.restaurantDao().insert(r); Toast.makeText(this, "Restaurant added — nice work!", Toast.LENGTH_SHORT).show(); finish(); });
  }
  @Override protected void onActivityResult(int req, int res, Intent data){ super.onActivityResult(req,res,data);
    if (res!=RESULT_OK || data==null) return;
    if (req==1001){ Uri u = data.getData(); if (u!=null) photos = u.toString(); }
    if (req==1002){ Uri u = data.getData(); if (u!=null) video = u.toString(); }
  }
}
