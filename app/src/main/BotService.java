package com.hasib.glory;
import android.app.*;
import android.content.*;
import android.os.Build;
import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;

public class BotService extends Service {
    private static final String CHANNEL = "glory_engine";
    private Thread worker;
    @Override public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel c = new NotificationChannel(CHANNEL, "Glory Engine", NotificationManager.IMPORTANCE_LOW);
            getSystemService(NotificationManager.class).createNotificationChannel(c);
        }
    }
    private Notification makeNotification() {
        Intent stop = new Intent(this, StopReceiver.class);
        PendingIntent pi = PendingIntent.getBroadcast(this, 1, stop,
            PendingIntent.FLAG_UPDATE_CURRENT | (Build.VERSION.SDK_INT >= 23 ? PendingIntent.FLAG_IMMUTABLE : 0));
        return new Notification.Builder(this, CHANNEL).setContentTitle("HASIB-GLORY-BOT running")
            .setContentText("Python engine running locally • STOP to end")
            .setSmallIcon(android.R.drawable.stat_notify_sync)
            .addAction(new Notification.Action.Builder(null, "STOP", pi).build()).build();
    }
    @Override public int onStartCommand(Intent intent, int flags, int id) {
        String action = intent == null ? "START" : intent.getAction();
        if ("STOP".equals(action)) {
            stopForeground(true); stopSelf();
            // aiohttp run_app is blocking; terminate this app process to stop all Python workers.
            new Thread(() -> { try { Thread.sleep(300); } catch(Exception ignored) {}
                android.os.Process.killProcess(android.os.Process.myPid()); }).start();
            return START_NOT_STICKY;
        }
        startForeground(41, makeNotification());
        if (worker == null || !worker.isAlive()) {
            worker = new Thread(() -> {
                try {
                    if (!Python.isStarted()) Python.start(new AndroidPlatform(this));
                    Python.getInstance().getModule("main").callAttr("start_web");
                } catch (Throwable t) { android.util.Log.e("GloryPython", "Python engine failed", t); }
            }, "glory-python");
            worker.start();
        }
        return START_STICKY;
    }
    @Override public android.os.IBinder onBind(Intent i) { return null; }
}
