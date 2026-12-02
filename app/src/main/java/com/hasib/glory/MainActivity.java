package com.hasib.glory;
import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private WebView web;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout layout = new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL);
        TextView title = new TextView(this); title.setText("HASIB-GLORY-BOT  •  Local Android Engine");
        title.setTextSize(18); title.setPadding(16,18,16,12);
        Button start = new Button(this); start.setText("START BOT ENGINE");
        Button stop = new Button(this); stop.setText("STOP BOT ENGINE");
        web = new WebView(this); web.getSettings().setJavaScriptEnabled(true); web.setWebViewClient(new WebViewClient());
        layout.addView(title); layout.addView(start); layout.addView(stop);
        layout.addView(web, new LinearLayout.LayoutParams(-1,0,1)); setContentView(layout);
        start.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 7);
            Intent i = new Intent(this, BotService.class); i.setAction("START");
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i); else startService(i);
            web.postDelayed(() -> web.loadUrl("http://127.0.0.1:20000/"), 6000);
        });
        stop.setOnClickListener(v -> { Intent i = new Intent(this, BotService.class); i.setAction("STOP"); startService(i); });
    }
}
