package com.hasib.glory;
import android.content.*;
public class StopReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c, Intent i) {
   Intent s = new Intent(c, BotService.class); s.setAction("STOP");
   if (android.os.Build.VERSION.SDK_INT >= 26) c.startForegroundService(s); else c.startService(s);
 }
}
