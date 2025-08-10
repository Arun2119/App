package com.example.superappfinal.ui;
import android.content.Context; import android.graphics.pdf.PdfDocument; import android.graphics.Canvas; import android.graphics.Paint; import java.io.File; import java.io.FileOutputStream;
public class PdfUtil {
  public static String createReservationPdf(Context ctx, String title, String details) {
    try {
      PdfDocument doc = new PdfDocument();
      PdfDocument.PageInfo pi = new PdfDocument.PageInfo.Builder(300, 400, 1).create();
      PdfDocument.Page page = doc.startPage(pi);
      Canvas c = page.getCanvas(); Paint p = new Paint(); p.setTextSize(12);
      c.drawText(title, 10, 20, p); p.setTextSize(10);
      int y=40; for (String line: details.split("\n")) { c.drawText(line, 10, y, p); y+=14; }
      doc.finishPage(page);
      File f = new File(ctx.getExternalFilesDir(null), "reservation_"+System.currentTimeMillis()+".pdf");
      FileOutputStream out = new FileOutputStream(f); doc.writeTo(out); doc.close(); out.close();
      return f.getAbsolutePath();
    } catch (Exception e) { e.printStackTrace(); }
    return null;
  }
}
