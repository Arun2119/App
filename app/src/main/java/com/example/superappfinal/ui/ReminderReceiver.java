package com.example.superappfinal.ui;
import android.content.BroadcastReceiver; import android.content.Context; import android.content.Intent; import androidx.core.app.NotificationCompat; import androidx.core.app.NotificationManagerCompat;
public class ReminderReceiver extends BroadcastReceiver {
  @Override public void onReceive(Context ctx, Intent intent) {
    int id = intent.getIntExtra("resId", 0);
    NotificationCompat.Builder b = new NotificationCompat.Builder(ctx, "res_reminders").setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("Reservation coming up").setContentText("Your reservation is soon — open SuperApp for details").setPriority(NotificationCompat.PRIORITY_DEFAULT);
    NotificationManagerCompat.from(ctx).notify(id, b.build());
  }
}
