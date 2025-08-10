package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import android.widget.ImageView; import android.graphics.Bitmap; import android.widget.Toast;
import com.journeyapps.barcodescanner.BarcodeEncoder; import com.google.zxing.BarcodeFormat; import com.example.superappfinal.R;
public class QRActivity extends Activity {
  @Override protected void onCreate(Bundle s) { super.onCreate(s); setContentView(R.layout.activity_qr);
    ImageView iv = findViewById(R.id.ivQR); String payload = getIntent().getStringExtra("payload"); if (payload==null) payload="reservation:unknown";
    try { BarcodeEncoder encoder = new BarcodeEncoder(); Bitmap bmp = encoder.encodeBitmap(payload, BarcodeFormat.QR_CODE, 400, 400); iv.setImageBitmap(bmp); } catch (Exception e) { Toast.makeText(this, "QR failed", Toast.LENGTH_SHORT).show(); }
  }
}
