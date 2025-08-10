package com.example.superappfinal.ui;
import android.app.Activity; import android.os.Bundle; import com.journeyapps.barcodescanner.DecoratedBarcodeView; import com.journeyapps.barcodescanner.BarcodeCallback; import com.journeyapps.barcodescanner.BarcodeResult;
import android.widget.Toast; import com.example.superappfinal.R;
public class ScanActivity extends Activity {
  DecoratedBarcodeView dbv;
  @Override protected void onCreate(Bundle s) { super.onCreate(s); setContentView(R.layout.activity_scan);
    dbv = findViewById(R.id.dbv); dbv.decodeContinuous(new BarcodeCallback(){ public void barcodeResult(BarcodeResult r){ if (r!=null) { Toast.makeText(ScanActivity.this, "Scanned: "+r.getText(), Toast.LENGTH_LONG).show(); }}});
  }
  @Override protected void onPause(){ super.onPause(); dbv.pause(); }
  @Override protected void onResume(){ super.onResume(); dbv.resume(); }
}
